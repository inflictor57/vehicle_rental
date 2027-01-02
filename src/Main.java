
public class Main {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
                new Car("UBA 2345", "white", 130000, 45),
                new Motorcycle("UBC 234V", "black", 230000, 150),
                new Truck("ATR 678G", "pink", 340000, 3000)
        };
        var service = new RentalService(vehicles, new LongRentalDiscount());
        service.start();
    }

}