package uk.ac.westminster.products_api.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PhysicalProductTest {

    private PhysicalProduct monitor;

    @BeforeEach
    void setUp(){
        monitor = new PhysicalProduct(2L, "27-inch Monitor", 200.0, 5.4, "61cm x 41cm x 18cm");
    }

    @Test
    void applyDiscountWorksForRateBelowCap(){
        monitor.applyDiscount(0.18);

        assertEquals(164.0, monitor.getDiscountedPrice(), 0.001);
    }

    @Test
    void applyDiscountIsCappedAtTwentyPercent(){
        //physical products never get more than 20% off, even if a bigger rate is asked for
        monitor.applyDiscount(0.50);

        assertEquals(160.0, monitor.getDiscountedPrice(), 0.001);
    }

    @Test
    void applyDiscountRejectsNegativeRate(){
        assertThrows(IllegalArgumentException.class, () -> monitor.applyDiscount(-0.10));
    }

    @Test
    void getSummaryIncludesPhysicalDetails(){
        String summary = monitor.getSummary();

        assertTrue(summary.startsWith("Physical:"));
        assertTrue(summary.contains("61cm x 41cm x 18cm"));
    }
}
