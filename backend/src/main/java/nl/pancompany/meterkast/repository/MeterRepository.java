package nl.pancompany.meterkast.repository;

import nl.pancompany.meterkast.domain.Meter;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface MeterRepository extends JpaRepository<Meter, Long> {

    Optional<Meter> findByEan(String ean);
}
