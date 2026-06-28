package examples.current.discount.specific;

import java.util.List;

import static examples.current.discount.CustomerType.*;

public class DiscountStrategyFactory {

    public List<DiscountStrategy> getStrategies() {
        return List.of(
                new RegularDiscountStrategy(),
                new VIPDiscountStrategy(),
                new WholesaleDiscountStrategy(),
                new GeneralDiscountStrategy(NEW_CUSTOMER, 0.95),
                new GeneralDiscountStrategy(STUDENT, 0.9),
                new GeneralDiscountStrategy(SENIOR, 0.85),
                new GeneralDiscountStrategy(EMPLOYEE, 0.7)
        );
    }

}