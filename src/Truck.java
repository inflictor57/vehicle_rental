public class Truck extends Vehicle{
    private int loadKg;
    public Truck(String plate, String colour, double pricePerDay, boolean rented, int loadKg) {
        super(plate, colour, pricePerDay, rented);
        this.loadKg = loadKg;
    }

    @Override
    public String toString(){
        return "Truck: " + super.toString() + ", " + loadKg + " kilograms";
    }
}
