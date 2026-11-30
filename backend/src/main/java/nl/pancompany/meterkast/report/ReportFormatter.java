package nl.pancompany.meterkast.report;

import nl.pancompany.meterkast.web.DailyUsage;
import org.apache.commons.text.StringSubstitutor;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

@Component
public class ReportFormatter {

    private static final String TEMPLATE =
            "Meter ${ean} used ${total} kWh on ${date} (${intervals}/${expected} intervals, status ${status}).";

    public String format(DailyUsage usage) {
        Map<String, Object> values = new HashMap<>();
        values.put("ean", usage.getEan());
        values.put("total", usage.getTotalKwh());
        values.put("date", usage.getDate());
        values.put("intervals", usage.getIntervals());
        values.put("expected", usage.getExpectedIntervals());
        values.put("status", usage.getStatus());
        return new StringSubstitutor(values).replace(TEMPLATE);
    }
}
