public class NoDiscount implements DiscountPolicy{


    @Override
    public double apply(long days, double amount) {
        return amount;
    }
}
