package nl.pancompany.meterkast.service;

import org.junit.Test;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class MeterServiceEanTest {

    @Test
    public void acceptsValidEan() {
        assertTrue(MeterService.isValidEan("871234567890000004"));
    }

    @Test
    public void rejectsWrongCheckDigit() {
        assertFalse(MeterService.isValidEan("871234567890000005"));
    }

    @Test
    public void rejectsWrongLength() {
        assertFalse(MeterService.isValidEan("87123456789"));
    }
}
