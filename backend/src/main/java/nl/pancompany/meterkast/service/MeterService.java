package nl.pancompany.meterkast.service;

import nl.pancompany.meterkast.domain.Meter;
import nl.pancompany.meterkast.domain.MeterReading;
import nl.pancompany.meterkast.repository.MeterReadingRepository;
import nl.pancompany.meterkast.repository.MeterRepository;
import nl.pancompany.meterkast.repository.MeterSearchRepository;
import nl.pancompany.meterkast.web.DailyUsage;
import nl.pancompany.meterkast.web.MeterSummary;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
public class MeterService {

    @Autowired
    private MeterRepository meterRepository;

    @Autowired
    private MeterReadingRepository readingRepository;

    @Autowired
    private MeterSearchRepository searchRepository;

    @Autowired
    private UsageCalculator usageCalculator;

    @Transactional(readOnly = true)
    public List<MeterSummary> listMeters() {
        List<MeterSummary> result = new ArrayList<>();
        for (Meter meter : meterRepository.findAll()) {
            MeterSummary summary = new MeterSummary();
            summary.setEan(meter.getEan());
            summary.setAddress(meter.getStreet() + " " + meter.getHouseNumber());
            summary.setPostcode(meter.getPostcode());
            summary.setCity(meter.getCity());
            summary.setReadingCount(meter.getReadings().size());
            result.add(summary);
        }
        return result;
    }

    @Transactional(readOnly = true)
    public MeterSummary getMeter(String ean) {
        Meter meter = meterRepository.findByEan(ean).orElse(null);
        if (meter == null) {
            return null;
        }
        MeterSummary summary = new MeterSummary();
        summary.setEan(meter.getEan());
        summary.setAddress(meter.getStreet() + " " + meter.getHouseNumber());
        summary.setPostcode(meter.getPostcode());
        summary.setCity(meter.getCity());
        summary.setReadingCount(meter.getReadings().size());
        return summary;
    }

    public List<Map<String, Object>> search(String postcode) {
        return searchRepository.findByPostcode(postcode);
    }

    @Transactional(readOnly = true)
    public DailyUsage getDailyUsage(String ean, LocalDate day) {
        if (!isValidEan(ean)) {
            throw new IllegalArgumentException("Invalid EAN: " + ean);
        }
        if (!meterRepository.findByEan(ean).isPresent()) {
            return null;
        }
        List<MeterReading> readings = readingRepository
                .findByMeterEanAndIntervalStartGreaterThanEqualAndIntervalStartLessThanOrderByIntervalStart(
                        ean, usageCalculator.startOfDay(day), usageCalculator.endOfDay(day));
        return usageCalculator.calculate(ean, day, readings);
    }

    /**
     * EAN-18 (GS1) validation: 18 digits, Dutch energy meters start with 87, last digit is a mod-10 check digit.
     */
    public static boolean isValidEan(String ean) {
        if (ean == null || ean.length() != 18) {
            return false;
        }
        for (int i = 0; i < ean.length(); i++) {
            if (!Character.isDigit(ean.charAt(i))) {
                return false;
            }
        }
        if (!ean.startsWith("87")) {
            return false;
        }
        int sum = 0;
        for (int i = 0; i < 17; i++) {
            int digit = ean.charAt(16 - i) - '0';
            sum += (i % 2 == 0) ? digit * 3 : digit;
        }
        int check = (10 - (sum % 10)) % 10;
        return check == ean.charAt(17) - '0';
    }
}
