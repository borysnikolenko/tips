package examples.current.discount.specific;

import examples.current.discount.CustomerType;

// 3) Regular customers shouldn't get this extra discount at all.
class RegularDiscountStrategy implements DiscountStrategy {

    @Override
    public boolean applies(CustomerType customerType) {
        return customerType == CustomerType.REGULAR;
    }

    @Override
    public double apply(double amount) {
        return amount;
    }

}
