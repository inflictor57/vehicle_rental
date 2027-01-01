public class Car extends Vehicle{
private int seats;

    public Car(String plate, String colour, double pricePerDay, int seats) {
        super(plate, colour, pricePerDay);
        this.seats = seats;
    }

    @Override
    public String toString(){
        return "Car: " + super.toString() + ", " + seats + " seats";
     }

    @Override
    public String getType() {
        return "Car";
    }

    @Override
    public int getLateFeePercent() {
        return 10;
    }
}
