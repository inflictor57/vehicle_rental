public class Vehicle {
    private String plate;
    private String colour;
    private double pricePerDay;
    private boolean rented;

    public Vehicle(String plate, String colour, double pricePerDay, boolean rented) {
        this.plate = plate;
        this.colour = colour;
        this.pricePerDay = pricePerDay;
        this.rented = rented;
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

    public boolean isRented() {
        return rented;
    }

    public double calculateTotal(int days) {
        int chargedDays = Math.max(days, 1);
        return chargedDays*pricePerDay;
    }

    @Override
    public String toString(){
        return plate + " " + colour + ", " + pricePerDay;
    }
}