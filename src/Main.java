import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Vehicle[] vehicles = {
                new Car("UBA 2345", "white", 130000, false, 45),
                new Motorcycle("UBC 234V", "black", 230000, true, 150),
                new Truck("ATR 678G", "pink", 340000, true, 3000)
        };
        var service = new RentalService(vehicles);
        service.start();
        scanner.close();
    }

    public static void printMenu(){
        System.out.println("-----------MENU-----------");
        System.out.println("1. List all vehicles");
        System.out.println("2. List free vehicles");
        System.out.println("3. Find by plate");
        System.out.println("4. Calculate Price");
        System.out.println("5. Exit");
    }

}