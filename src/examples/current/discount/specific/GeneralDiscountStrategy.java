package examples.current.discount.specific;

import examples.current.discount.CustomerType;

class GeneralDiscountStrategy implements DiscountStrategy {

    private final CustomerType customerType;
    private final double discount;

    GeneralDiscountStrategy(CustomerType customerType, double discount) {
        this.customerType = customerType;
        this.discount = discount;
    }

    @Override
    public boolean applies(CustomerType type) {
        return customerType == type;
    }

    @Override
    public double apply(double amount) {
        var coefficient = discount;
        if (amount > 1000) {
            coefficient = coefficient - 0.03;
        }
        return amount * coefficient;
    }

}
