public class Motorcycle extends Vehicle{
    private int engineCc;
    public Motorcycle(String plate, String colour, double pricePerDay, boolean rented, int engineCc) {
        super(plate, colour, pricePerDay, rented);
        this.engineCc = engineCc;
    }

    @Override
    public String toString(){
        return "Motorcycle: " + super.toString() + ", " + engineCc + " Engine CC";
    }
}
