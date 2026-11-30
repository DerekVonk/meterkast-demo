package nl.pancompany.meterkast.config;

import nl.pancompany.meterkast.domain.Meter;
import nl.pancompany.meterkast.domain.MeterReading;
import nl.pancompany.meterkast.repository.MeterRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.Duration;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Arrays;
import java.util.List;

/**
 * Seeds deterministic demo data: 25 meters with quarter-hour readings on four days,
 * including both DST transition days of 2026. Meter #1 misses two hours on 2026-03-30.
 */
@Component
public class DataSeeder implements CommandLineRunner {

    static final int METER_COUNT = 25;
    static final List<LocalDate> DAYS = Arrays.asList(
            LocalDate.of(2026, 3, 29),
            LocalDate.of(2026, 3, 30),
            LocalDate.of(2026, 10, 25),
            LocalDate.of(2026, 10, 26));

    private final MeterRepository meterRepository;
    private final ZoneId zone;

    public DataSeeder(MeterRepository meterRepository, @Value("${meterkast.timezone}") String timezone) {
        this.meterRepository = meterRepository;
        this.zone = ZoneId.of(timezone);
    }

    @Override
    public void run(String... args) {
        for (int i = 0; i < METER_COUNT; i++) {
            Meter meter = new Meter(ean(i), "Lagedijk", String.valueOf(i + 1),
                    "15" + (40 + i % 10) + "AB", "Zaandijk");
            BigDecimal kwhPerQuarter = new BigDecimal("0.125").multiply(BigDecimal.valueOf(1 + i % 4));
            for (LocalDate day : DAYS) {
                Instant start = day.atStartOfDay(zone).toInstant();
                Instant end = day.plusDays(1).atStartOfDay(zone).toInstant();
                int quarter = 0;
                for (Instant t = start; t.isBefore(end); t = t.plus(Duration.ofMinutes(15))) {
                    boolean gap = i == 1 && day.equals(LocalDate.of(2026, 3, 30)) && quarter >= 40 && quarter < 48;
                    if (!gap) {
                        meter.getReadings().add(new MeterReading(meter, t, kwhPerQuarter));
                    }
                    quarter++;
                }
            }
            meterRepository.save(meter);
        }
    }

    /** 17-digit payload 87123456789 + 6-digit index, followed by the GS1 mod-10 check digit. */
    static String ean(int index) {
        String payload = "87123456789" + String.format("%06d", index);
        int sum = 0;
        for (int i = 0; i < 17; i++) {
            int digit = payload.charAt(16 - i) - '0';
            sum += (i % 2 == 0) ? digit * 3 : digit;
        }
        return payload + ((10 - (sum % 10)) % 10);
    }
}
