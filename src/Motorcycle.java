public class Motorcycle extends Vehicle{
    private int engineCc;
    public Motorcycle(String plate, String colour, double pricePerDay, int engineCc) {
        super(plate, colour, pricePerDay);
        this.engineCc = engineCc;
    }

    @Override
    public String toString(){
        return "Motorcycle: " + super.toString() + ", " + engineCc + " Engine CC";
    }

    @Override
    public String getType() {
        return "Motorcycle";
    }

    @Override
    public int getLateFeePercent() {
        return 5;
    }
}
