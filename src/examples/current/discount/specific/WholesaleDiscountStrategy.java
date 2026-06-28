package examples.current.discount.specific;

import examples.current.discount.CustomerType;

// 2) Wholesale clients - Only if they hit $5,000.
class WholesaleDiscountStrategy implements DiscountStrategy {

    @Override
    public boolean applies(CustomerType customerType) {
        return customerType == CustomerType.WHOLESALE;
    }

    @Override
    public double apply(double amount) {
        if (amount > 5000) {
            return amount * 0.57;
        }
        return amount * 0.60;
    }

}
