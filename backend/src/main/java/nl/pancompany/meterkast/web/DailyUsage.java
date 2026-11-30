package nl.pancompany.meterkast.web;

import java.math.BigDecimal;

public class DailyUsage {

    private String ean;
    private String date;
    private int intervals;
    private int expectedIntervals;
    private BigDecimal totalKwh;
    private String status;

    public String getEan() { return ean; }
    public void setEan(String ean) { this.ean = ean; }
    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }
    public int getIntervals() { return intervals; }
    public void setIntervals(int intervals) { this.intervals = intervals; }
    public int getExpectedIntervals() { return expectedIntervals; }
    public void setExpectedIntervals(int expectedIntervals) { this.expectedIntervals = expectedIntervals; }
    public BigDecimal getTotalKwh() { return totalKwh; }
    public void setTotalKwh(BigDecimal totalKwh) { this.totalKwh = totalKwh; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
