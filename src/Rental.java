import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Rental {
    private Customer customer;
    private Vehicle vehicle;
    private LocalDate startDate;

    public Rental(Customer customer, LocalDate dueDate, LocalDate startDate, Vehicle vehicle) {
        this.customer = customer;
        this.dueDate = dueDate;
        this.startDate = startDate;
        this.vehicle = vehicle;
    }

    private LocalDate dueDate;
    private LocalDate returnDate;

    public double calculateTotal(LocalDate returnDate, DiscountPolicy discountPolicy){
        long normalDays = Math.max(ChronoUnit.DAYS.between(startDate, dueDate), 1);
        long lateDays = Math.max(ChronoUnit.DAYS.between(dueDate, returnDate), 0);
        double percent = vehicle.getLateFeePercent();
        double price = vehicle.getPricePerDay();
        double normalCost = discountPolicy.apply(normalDays, normalDays * price);
        double lateCost = lateDays * price * (1 + percent/100);
        return normalCost + lateCost;

    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(LocalDate returnDate) {
        this.returnDate = returnDate;
    }
}
