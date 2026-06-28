package examples.current.discount;

import examples.current.discount.specific.*;

import java.util.List;

public class Discount {

    static class Calculator {
        List<DiscountStrategy> strategies = new DiscountStrategyFactory().getStrategies();

        double calculateDiscount(CustomerType type, double amount) {
            return strategies.stream()
                    .filter(s -> s.applies(type))
                    .findFirst()
                    .map(s -> s.apply(amount))
                    .orElse(amount);

        }
    }
}