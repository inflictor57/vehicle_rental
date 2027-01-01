public abstract class Vehicle {
    private String plate;
    private String colour;
    private double pricePerDay;

    public Vehicle(String plate, String colour, double pricePerDay) {
        this.plate = plate;
        this.colour = colour;
        this.pricePerDay = pricePerDay;
    }

    public String getPlate() {
        return plate;
    }

    public String getColour(){
        return colour;
    }

    public double getPricePerDay (){
        return pricePerDay;
    }

    public double calculateTotal(int days) {
        int chargedDays = Math.max(days, 1);
        return chargedDays*pricePerDay;
    }

    @Override
    public String toString(){
        return plate + " " + colour + ", " + pricePerDay;
    }

    public abstract String getType();
    public abstract int getLateFeePercent();
}