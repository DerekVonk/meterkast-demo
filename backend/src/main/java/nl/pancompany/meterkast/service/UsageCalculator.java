package nl.pancompany.meterkast.service;

import nl.pancompany.meterkast.domain.MeterReading;
import nl.pancompany.meterkast.web.DailyUsage;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.List;

/**
 * Aggregates quarter-hour readings into a daily usage figure and judges whether the day is complete.
 */
@Component
public class UsageCalculator {

    public static final int INTERVALS_PER_DAY = 96;

    private final ZoneId zone;

    public UsageCalculator(@Value("${meterkast.timezone}") String timezone) {
        this.zone = ZoneId.of(timezone);
    }

    public Instant startOfDay(LocalDate day) {
        return day.atStartOfDay(zone).toInstant();
    }

    public Instant endOfDay(LocalDate day) {
        return day.plusDays(1).atStartOfDay(zone).toInstant();
    }

    public DailyUsage calculate(String ean, LocalDate day, List<MeterReading> readings) {
        BigDecimal total = BigDecimal.ZERO;
        for (int i = 0; i < readings.size(); i++) {
            total = total.add(readings.get(i).getKwh());
        }

        int count = readings.size();
        String status;
        if (count == INTERVALS_PER_DAY) {
            status = "COMPLETE";
        } else if (count < INTERVALS_PER_DAY) {
            status = "INCOMPLETE";
        } else {
            status = "INVALID";
        }

        DailyUsage usage = new DailyUsage();
        usage.setEan(ean);
        usage.setDate(day.toString());
        usage.setIntervals(count);
        usage.setExpectedIntervals(INTERVALS_PER_DAY);
        usage.setTotalKwh(total.setScale(3, RoundingMode.HALF_UP));
        usage.setStatus(status);
        return usage;
    }
}
