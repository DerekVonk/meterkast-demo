package nl.pancompany.meterkast.web;

import nl.pancompany.meterkast.report.ReportFormatter;
import nl.pancompany.meterkast.service.MeterService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/meters")
public class MeterController {

    @Autowired
    private MeterService meterService;

    @Autowired
    private ReportFormatter reportFormatter;

    @GetMapping
    public List<MeterSummary> list() {
        return meterService.listMeters();
    }

    @GetMapping("/search")
    public List<MeterSummary> search(@RequestParam("postcode") String postcode) {
        List<Map<String, Object>> rows = meterService.search(postcode);
        List<MeterSummary> result = new ArrayList<>();
        for (Map<String, Object> row : rows) {
            MeterSummary s = new MeterSummary();
            s.setEan((String) row.get("EAN"));
            s.setAddress(row.get("STREET") + " " + row.get("HOUSE_NUMBER"));
            s.setPostcode((String) row.get("POSTCODE"));
            s.setCity((String) row.get("CITY"));
            result.add(s);
        }
        return result;
    }

    @GetMapping("/{ean}")
    public ResponseEntity<?> get(@PathVariable String ean) {
        if (ean == null || !ean.matches("\\d{18}")) {
            Map<String, String> error = new HashMap<>();
            error.put("error", "EAN must be 18 digits");
            return ResponseEntity.badRequest().body(error);
        }
        MeterSummary meter = meterService.getMeter(ean);
        if (meter == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(meter);
    }

    @GetMapping("/{ean}/usage")
    public ResponseEntity<?> usage(@PathVariable String ean, @RequestParam("date") String date) {
        if (ean == null || !ean.matches("\\d{18}")) {
            Map<String, String> error = new HashMap<>();
            error.put("error", "EAN must be 18 digits");
            return ResponseEntity.badRequest().body(error);
        }
        LocalDate day;
        try {
            day = LocalDate.parse(date);
        } catch (DateTimeParseException e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", "date must be yyyy-MM-dd");
            return ResponseEntity.badRequest().body(error);
        }
        if (day.isAfter(LocalDate.now())) {
            Map<String, String> error = new HashMap<>();
            error.put("error", "date must not be in the future");
            return ResponseEntity.badRequest().body(error);
        }
        try {
            DailyUsage usage = meterService.getDailyUsage(ean, day);
            if (usage == null) {
                return ResponseEntity.notFound().build();
            }
            return ResponseEntity.ok(usage);
        } catch (IllegalArgumentException e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(error);
        }
    }

    @GetMapping(value = "/{ean}/report", produces = MediaType.TEXT_PLAIN_VALUE)
    public ResponseEntity<String> report(@PathVariable String ean, @RequestParam("date") String date) {
        if (ean == null || !ean.matches("\\d{18}")) {
            return ResponseEntity.badRequest().body("EAN must be 18 digits");
        }
        LocalDate day;
        try {
            day = LocalDate.parse(date);
        } catch (DateTimeParseException e) {
            return ResponseEntity.badRequest().body("date must be yyyy-MM-dd");
        }
        try {
            DailyUsage usage = meterService.getDailyUsage(ean, day);
            if (usage == null) {
                return ResponseEntity.notFound().build();
            }
            return ResponseEntity.ok(reportFormatter.format(usage));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
