package nl.pancompany.meterkast.repository;

import nl.pancompany.meterkast.domain.MeterReading;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.Instant;
import java.util.List;

public interface MeterReadingRepository extends JpaRepository<MeterReading, Long> {

    List<MeterReading> findByMeterEanAndIntervalStartGreaterThanEqualAndIntervalStartLessThanOrderByIntervalStart(
            String ean, Instant fromInclusive, Instant toExclusive);
}
