package edu.practice;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class SubscriptionTest {
    private final Subscription subscription = new Subscription();

    @Test
    void regularPrice() {
        // Given
        int months = 3;
        // When
        double result = subscription.price(months);
        // Then
        assertEquals(597.0, result, 0.001);
    }

    @Test
    void invalidMonthsThrows() {
        // Given
        int months = -1;
        // When, Then
        assertThrows(IllegalArgumentException.class, () -> subscription.price(months));
    }

    @Test
    void discountForEightMonths() {
        // Given
        int months = 8;
        // When
        double result = subscription.price(months);
        // Then
        assertEquals(1432.8, result, 0.001);
    }

    @ParameterizedTest
    @CsvSource({
            "1, 199.0",
            "5, 995.0",
            "6, 1074.6",
            "12, 2149.2"
    })
    void priceOnBoundaries(int months, double expected) {
        assertEquals(expected, subscription.price(months), 0.001);
    }

    @ParameterizedTest
    @ValueSource(ints = {0, 13})
    void outOfRangeThrows(int months) {
        assertThrows(IllegalArgumentException.class, () -> subscription.price(months));
    }
}
