import java.time.LocalDate;
import java.util.Scanner;

public class RentalService {
    private Vehicle[] vehicles;

    public RentalService(Vehicle[] vehicles, DiscountPolicy discountPolicy) {
        this.vehicles = vehicles;
        this.discountPolicy = discountPolicy;
    }

    private Scanner scanner = new Scanner(System.in);
    private DiscountPolicy discountPolicy;



    private Rental[] rentals = new Rental[100];
    private int rentalCount = 0;

    private Rental findActiveRental(Vehicle vehicle){
        for (int i = 0; i < rentalCount; i++){
            if(rentals[i].getVehicle() == vehicle && rentals[i].getReturnDate() == null)
                return rentals[i];
        }

        return null;
    }

    private boolean isRented(Vehicle vehicle){
        return findActiveRental(vehicle) != null;
    }

    public void start() {
        int choice;
        do {
            printMenu();

            System.out.print("Choose: ");
            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    listVehicles(vehicles);
                    break;
                case 2:
                    listFreeVehicles(vehicles);
                    break;
                case 3:
                    System.out.print("Enter Plate Number: ");
                    String wanted = scanner.nextLine();
                    int index = findVehicle(wanted);

                    if (index == -1)
                        System.out.println("Not found");
                    else
                        System.out.println("Found: " + vehicles[index].getPlate() + " " + vehicles[index].getColour() + ", " + vehicles[index].getPricePerDay());
                    break;

                case 4:
                    System.out.print("Enter Plate Number: ");
                    String plate = scanner.nextLine();
                    int found = findVehicle(plate);

                    if (found == -1) {
                        System.out.println("Not found");
                    } else {
                        System.out.print("Number of days: ");
                        int days = scanner.nextInt();
                        double total = vehicles[found].calculateTotal(days);
                        System.out.println("Total: " + total);
                        scanner.nextLine();
                    }
                    break;
                case 5:
                    System.out.print("Enter Plate Number: ");
                    String rentPlate = scanner.nextLine();
                    int position = findVehicle(rentPlate);

                    if(position == -1){
                        System.out.println("Not Found");
                    } else if (isRented(vehicles[position])){
                        System.out.println("Already Rented");
                    } else {
                        System.out.print("First Name: ");
                        String firstName = scanner.nextLine();

                        System.out.print("Last Name: ");
                        String lastName = scanner.nextLine();

                        System.out.print("Address: ");
                        String address = scanner.nextLine();

                        int age;
                        do {
                            System.out.print("Age (18 and Older): ");
                            age = scanner.nextInt();
                        } while (!(age >= 18));
                        scanner.nextLine();

                        System.out.print("Start date (like 2027-01-01): ");
                        LocalDate start = LocalDate.parse(scanner.nextLine());

                        System.out.print("Due Date: ");
                        LocalDate due = LocalDate.parse(scanner.nextLine());


                        var customer = new Customer(firstName, lastName, address, age);
                        rentals[rentalCount] = new Rental(customer, due, start, vehicles[position]);
                        rentalCount++;
                        System.out.println("Rented");
                    }

                    break;
                case 6:
                    System.out.print("Enter Plate Number: ");
                    String returnPlate = scanner.nextLine();
                    int spot = findVehicle(returnPlate);

                    if (spot == -1) {
                        System.out.println("Not found");
                    } else {
                        Rental rental = findActiveRental(vehicles[spot]);

                        if (rental == null) {
                            System.out.println("This vehicle is not rented");
                        } else {
                            System.out.print("Return date: ");
                            LocalDate returned = LocalDate.parse(scanner.nextLine());
                            rental.setReturnDate(returned);
                            System.out.println("Total: " + rental.calculateTotal(returned, discountPolicy));
                        }
                    }
                    break;
                case 7:
                    System.out.println("Good Bye");
                    break;
                default:
                    System.out.println("Invalid Choice");


            }
        } while (choice != 7);

        scanner.close();
    }
    private static void printMenu(){
        System.out.println("-----------MENU-----------");
        System.out.println("1. List all vehicles");
        System.out.println("2. List free vehicles");
        System.out.println("3. Find by plate");
        System.out.println("4. Calculate Price");
        System.out.println("5. Rent");
        System.out.println("6. Return");
        System.out.println("7. Exit");
    }

    private void listVehicles(Vehicle[] vehicles){
        System.out.println("All Vehicles");
        for (int i = 0; i < vehicles.length; i++) {
            System.out.println(vehicles[i]);
        }
    }

    private void listFreeVehicles(Vehicle[] vehicles){
        System.out.println("Vehicles Available");
        for (int i = 0; i < vehicles.length; i++) {
            if (!isRented(vehicles[i]))
                System.out.println(vehicles[i]);
        }
    }

    private int findVehicle(String wanted) {
        for (int i = 0; i < vehicles.length; i++){
            if(vehicles[i].getPlate().equalsIgnoreCase(wanted))
                return i;
        }
        return -1;
    }
}