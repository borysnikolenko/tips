package examples.current.discount.specific;

import examples.current.discount.CustomerType;

// 1) VIP customers should get that extra discount starting from $500
class VIPDiscountStrategy implements DiscountStrategy {

    @Override
    public boolean applies(CustomerType customerType) {
        return customerType == CustomerType.VIP;
    }

    @Override
    public double apply(double amount) {
        if (amount > 500) {
            return amount * 0.77;
        }
        return amount * 0.80;
    }

}
