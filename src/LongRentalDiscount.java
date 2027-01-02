public class LongRentalDiscount implements DiscountPolicy{
    @Override
    public double apply(long days, double amount) {
        if (days >= 7) {
            return amount * 0.9;
        }

        return amount;
    }
}
