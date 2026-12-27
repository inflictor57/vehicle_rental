import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("License plate: ");
        String licensePlate = scanner.nextLine();

        System.out.print("Colour: ");
        String colour = scanner.nextLine();

        System.out.print("Price Per Day: ");
        double pricePerDay = scanner.nextDouble();

        System.out.println("--- Vehicle ---");
        System.out.println("Plate: " + licensePlate);
        System.out.println("Colour: " + colour);
        System.out.println("Price Per Day: " + pricePerDay);

        System.out.println("Thank you");
    }
}