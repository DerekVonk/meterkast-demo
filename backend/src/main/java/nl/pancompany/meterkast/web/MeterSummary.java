package nl.pancompany.meterkast.web;

public class MeterSummary {

    private String ean;
    private String address;
    private String postcode;
    private String city;
    private int readingCount;

    public String getEan() { return ean; }
    public void setEan(String ean) { this.ean = ean; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public String getPostcode() { return postcode; }
    public void setPostcode(String postcode) { this.postcode = postcode; }
    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }
    public int getReadingCount() { return readingCount; }
    public void setReadingCount(int readingCount) { this.readingCount = readingCount; }
}
