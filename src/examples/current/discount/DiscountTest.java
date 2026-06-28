package examples.current.discount;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import static org.junit.jupiter.api.Assertions.assertEquals;

class DiscountTest {

    private final Discount.Calculator calculator = new Discount.Calculator();

    @ParameterizedTest
    @CsvSource({
            "NEW_CUSTOMER, 100.0, 95.0",
            "STUDENT, 100.0, 90.0",
            "SENIOR, 100.0, 85.0",
            "VIP, 100.0, 80.0",
            "VIP, 1000.0, 770.0",
            "EMPLOYEE, 100.0, 70.0",
            "WHOLESALE, 100.0, 60.0",
            "WHOLESALE, 10000.0, 5700.0",
            "REGULAR, 100.0, 100.0",
            "REGULAR, 1000.0, 1000.0",
    })
    void shouldCalculateCorrectDiscountForAllTypes(CustomerType type, double amount, double expected) {
        assertEquals(expected, calculator.calculateDiscount(type, amount));
    }

}