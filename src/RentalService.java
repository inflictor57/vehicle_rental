import java.util.Scanner;

public class RentalService {
    private Vehicle[] vehicles;
    private Scanner scanner = new Scanner(System.in);

    public RentalService(Vehicle[] vehicles) {
        this.vehicles = vehicles;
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
                    int index = findVehicle(vehicles, wanted);

                    if (index == -1)
                        System.out.println("Not found");
                    else
                        System.out.println("Found: " + vehicles[index].getPlate() + " " + vehicles[index].getColour() + ", " + vehicles[index].getPricePerDay());
                    break;

                case 4:
                    System.out.print("Enter Plate Number: ");
                    String plate = scanner.nextLine();
                    int found = findVehicle(vehicles, plate);

                    if (found == -1) {
                        System.out.println("Not found");
                    } else {
                        System.out.print("Number of days: ");
                        int days = scanner.nextInt();
                        double total = vehicles[found].calculateTotal(days);
                        System.out.println("Total: " + total);
                    }
                    break;
                case 5:
                    System.out.println("Goodbye");
                    break;
                default:
                    System.out.println("Invalid Choice");


            }
        } while (choice != 5);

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

    public void listVehicles(Vehicle[] vehicles){
        System.out.println("All Vehicles");
        for (int i = 0; i < vehicles.length; i++) {
            System.out.println(vehicles[i]);
        }
    }

    public void listFreeVehicles(Vehicle[] vehicles){
        System.out.println("Vehicles Available");
        for (int i = 0; i < vehicles.length; i++) {
            if (!vehicles[i].isRented())
                System.out.println(vehicles[i]);
        }
    }

    public int findVehicle(Vehicle[] vehicles, String wanted) {
        for (int i = 0; i < vehicles.length; i++){
            if(vehicles[i].getPlate().equalsIgnoreCase(wanted))
                return i;
        }
        return -1;
    }// move your other methods here and remove "static"
}