package nl.pancompany.meterkast.domain;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.ManyToOne;
import java.math.BigDecimal;
import java.time.Instant;

/**
 * One quarter-hour (PTU) interval reading. intervalStart is the UTC start of the interval.
 */
@Entity
public class MeterReading {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    private Meter meter;

    @Column(nullable = false)
    private Instant intervalStart;

    @Column(nullable = false, precision = 10, scale = 3)
    private BigDecimal kwh;

    public MeterReading() {
    }

    public MeterReading(Meter meter, Instant intervalStart, BigDecimal kwh) {
        this.meter = meter;
        this.intervalStart = intervalStart;
        this.kwh = kwh;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Meter getMeter() { return meter; }
    public void setMeter(Meter meter) { this.meter = meter; }
    public Instant getIntervalStart() { return intervalStart; }
    public void setIntervalStart(Instant intervalStart) { this.intervalStart = intervalStart; }
    public BigDecimal getKwh() { return kwh; }
    public void setKwh(BigDecimal kwh) { this.kwh = kwh; }
}
