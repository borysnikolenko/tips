package examples.current.discount.specific;

import examples.current.discount.CustomerType;
import examples.current.discount.Discount;

public interface DiscountStrategy {

    boolean applies(CustomerType customerType);

    double apply(double amount);

}
