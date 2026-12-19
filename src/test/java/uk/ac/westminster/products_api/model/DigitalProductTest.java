package uk.ac.westminster.products_api.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DigitalProductTest {

    private DigitalProduct ebook;

    //runs before every test, so each test starts with a fresh product
    @BeforeEach
    void setUp(){
        ebook = new DigitalProduct(1L, "Clean code (E-book)", 100.0, "/downloads/clean-code.pdf", 4.2);
    }

    // ---- price rule: a price can never be negative ----

    @Test
    void setPriceUpdatesPriceWhenValid(){
        ebook.setPrice(80.0);

        assertEquals(80.0, ebook.getPrice(), 0.001);
    }

    @Test
    void setPriceRejectsNegativePrice(){
        assertThrows(IllegalArgumentException.class, () -> ebook.setPrice(-0.01));
        assertEquals(100.0, ebook.getPrice(), 0.001); //price is unchanged
    }

    @Test
    void constructorRejectsNegativePrice(){
        assertThrows(IllegalArgumentException.class,
                () -> new DigitalProduct(1L, "E-book", -1.0, "/downloads/e.pdf", 1.0));
    }

    // ---- discount rule: rate must be between 0 and 0.20 ----

    @Test
    void applyDiscountWorksForNormalRate(){
        ebook.applyDiscount(0.15);

        assertEquals(85.0, ebook.getDiscountedPrice(), 0.001);
    }

    @Test
    void applyDiscountOfZeroKeepsFullPrice(){
        ebook.applyDiscount(0);

        assertEquals(100.0, ebook.getDiscountedPrice(), 0.001);
    }

    @Test
    void applyDiscountAcceptsExactlyTwentyPercent(){
        ebook.applyDiscount(0.20);

        assertEquals(80.0, ebook.getDiscountedPrice(), 0.001);
    }

    @Test
    void applyDiscountRejectsNegativeRate(){
        assertThrows(IllegalArgumentException.class, () -> ebook.applyDiscount(-0.01));
    }

    @Test
    void applyDiscountRejectsRateAboveTwentyPercent(){
        assertThrows(IllegalArgumentException.class, () -> ebook.applyDiscount(0.21));
    }

    @Test
    void getSummaryIncludesDigitalDetails(){
        String summary = ebook.getSummary();

        assertTrue(summary.startsWith("Digital:"));
        assertTrue(summary.contains("/downloads/clean-code.pdf"));
    }
}
