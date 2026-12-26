package edu.course.lab03;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class DiscountPolicyTest {

    @Test
    void noDiscountReturnsOriginalPrice() {
        assertEquals(125.0, new NoDiscount().apply(125.0));
    }

    @Test
    void noDiscountRejectsNegativePrice() {
        assertThrows(IllegalArgumentException.class, () -> new NoDiscount().apply(-1));
    }

    @Test
    void percentDiscountAppliesTwentyPercent() {
        assertEquals(80.0, new PercentDiscount(20).apply(100), 0.000001);
    }

    @Test
    void percentDiscountValidatesPercentAndPrice() {
        assertThrows(IllegalArgumentException.class, () -> new PercentDiscount(-1));
        assertThrows(IllegalArgumentException.class, () -> new PercentDiscount(101));
        assertThrows(IllegalArgumentException.class, () -> new PercentDiscount(20).apply(-1));
    }

    @Test
    void priceCalculatorCanReplaceDiscountPolicy() {
        PriceCalculator calculator = new PriceCalculator(new NoDiscount());
        assertEquals(100.0, calculator.calculate(100), 0.000001);

        calculator = new PriceCalculator(new PercentDiscount(20));
        assertEquals(80.0, calculator.calculate(100), 0.000001);
    }
}
