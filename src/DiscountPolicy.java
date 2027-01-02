public interface DiscountPolicy {
    double apply(long days, double amount);
}