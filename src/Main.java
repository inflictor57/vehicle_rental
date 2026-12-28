import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String[] plates = {"UBA 123A", "UBB 456B", "UBC 789C"};
        String[] colours = {"white", "yellow", "pink"};
        double[] pricesPerDay = {130000, 430000, 670000};
        boolean[] rented = {false, true, false};
        int choice;



        do {
            printMenu();

            System.out.print("Choose: ");
            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    listVehicles(plates, colours, pricesPerDay);
                    break;
                case 2:
                    listFreeVehicles(plates, colours, pricesPerDay, rented);
                    break;
                case 3:
                    System.out.print("Enter Plate Number: ");
                    String wanted = scanner.nextLine();
                    int index = findVehicle(plates, wanted);

                    if (index == -1)
                        System.out.println("Not found");
                    else
                        System.out.println("Found: " + plates[index] + " " + colours[index] + ", " + pricesPerDay[index]);
                    break;
                case 4:
                    System.out.println("Goodbye");
                    break;
                default:
                    System.out.println("Invalid Choice");


            }
        } while (choice != 4);

        scanner.close();
    }

    public static void printMenu(){
        System.out.println("-----------MENU-----------");
        System.out.println("1. List all vehicles");
        System.out.println("2. List free vehicles");
        System.out.println("3. Find by plate");
        System.out.println("4. Exit");
    }

    static void listVehicles(String[] plates, String[] colours, double[] pricesPerDay){
        System.out.println("All Vehicles");
        for (int i = 0; i < plates.length; i++) {
            System.out.println(plates[i] + " " + colours[i] + ", " + pricesPerDay[i]);
        }
    }

    static void listFreeVehicles(String[] plates, String[] colours, double[] pricesPerDay, boolean[] rented){
        System.out.println("Vehicles Available");
        for (int i = 0; i < plates.length; i++) {
            if (!rented[i])
                System.out.println(plates[i] + " " + colours[i] + ", " + pricesPerDay[i]);
        }
    }
    static int findVehicle(String[] plates, String wanted) {
        for (int i = 0; i < plates.length; i++){
            if(plates[i].equalsIgnoreCase(wanted))
            return i;
        }
        return -1;
    }

}