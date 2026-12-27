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

        System.out.print("Is the vehicle Rented (Yes/No): ");
        String rented = scanner.next();

        boolean isRented = rented.equalsIgnoreCase("yes");

        System.out.println("-----------MENU-----------");
        System.out.println("1. Show Vehicle Details");
        System.out.println("2. Check if the vehicle is free");
        System.out.println("3. Exit");

        System.out.print("Choose: ");
        int choice = scanner.nextInt();

        switch (choice){
            case 1:
                System.out.println("--- Vehicle ---");
                System.out.println("Plate: " + licensePlate);
                System.out.println("Colour: " + colour);
                System.out.println("Price Per Day: " + pricePerDay);
                break;
            case 2:
                if(isRented)
                    System.out.println("The vehicle is rented");
                else
                    System.out.println("The vehicle is available");
                break;
            case 3:
                System.out.println("Goodbye");
                break;
            default:
                System.out.println("Invalid Choice");


        }

        scanner.close();
    }
}