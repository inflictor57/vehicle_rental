public class Truck extends Vehicle{
    private int loadKg;
    public Truck(String plate, String colour, double pricePerDay, int loadKg) {
        super(plate, colour, pricePerDay);
        this.loadKg = loadKg;
    }

    @Override
    public String toString(){
        return "Truck: " + super.toString() + ", " + loadKg + " kilograms";
    }

    @Override
    public String getType() {
        return "Truck";
    }

    @Override
    public int getLateFeePercent() {
        return 20;
    }
}
