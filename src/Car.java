public class Car extends Vehicle{
private int seats;

    public Car(String plate, String colour, double pricePerDay, boolean rented, int seats) {
        super(plate, colour, pricePerDay, rented);
        this.seats = seats;
    }

    @Override
    public String toString(){
        return "Car: " + super.toString() + ", " + seats + " seats";
     }
}
