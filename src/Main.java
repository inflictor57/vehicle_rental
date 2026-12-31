
public class Main {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
                new Car("UBA 2345", "white", 130000, false, 45),
                new Motorcycle("UBC 234V", "black", 230000, true, 150),
                new Truck("ATR 678G", "pink", 340000, true, 3000)
        };
        var service = new RentalService(vehicles);
        service.start();
    }

}