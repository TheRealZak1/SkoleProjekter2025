import java.util.Scanner;
import java.util.ArrayList;

public class Main {
    private static ArrayList<Trip> trips = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        boolean running = true;

        while (running) {
            printMenu();
            int choice = getIntInput("Vælg udfra følgdende valgmuligheder:");

            switch (choice) {
                case 1:
                    createTrip();
                    break;
                case 2:
                    listTrips();
                    break;
                case 0:
                    System.out.println("Afslutter programmet... ses!");
                    running = false;
                    break;
                default:
                    System.out.println("Ugyldigt valg, prøv igen!");
                    break;
            }

        }


    }

    private static void printMenu() {
        System.out.println("\n===== TRIP PLANNER MENU =====");
        System.out.println("1. Create trip");
        System.out.println("2. List trips");
        System.out.println("0. Exit");
        System.out.println("=============================");
    }

    //create trips -------------------------------------------

    private static void createTrip() {
        System.out.println("hvilken tur skal du have dig \n 1. -> skitur\n 2. -> strandtur");
        int type = getIntInput("VÆLG TYPE:");

        String country = getStringInput("Country: ");
        int duration = getIntInput("Duration (days): ");
        String startDate = getStringInput("Start date (yyyy-mm-dd): ");
        boolean baggage = getBooleanInput("Baggage (true/false): ");



    Trip newTrip;

            if(type ==1){
        boolean skiPass = getBooleanInput("Ski pass included? (true/false): ");
        int slopes = getIntInput("Number of slopes: ");
        newTrip = new SkiTrip(country, duration, startDate, baggage, skiPass, slopes);
    } else if(type ==2)

    {
        boolean allInclusive = getBooleanInput("All inclusive? (true/false): ");
        boolean hotelPool = getBooleanInput("Hotel has pool? (true/false): ");
        newTrip = new BeachTrip(country, duration, startDate, baggage, allInclusive, hotelPool);
    } else

    {
        System.out.println("Invalid type. Trip ikke oprettet");
        return;
    }
            trips.add(newTrip);
            System.out.println("Trip successfully lavet!");

}
    private static void listTrips() {
        System.out.println("\n===== LIST OF TRIPS =====");
        if (trips.isEmpty()) {
            System.out.println("Ingen trips endnu");
        } else {
            for (int i = 0; i < trips.size(); i++) {
                System.out.println((i + 1) + ". " + trips.get(i));
            }
        }
}

    // ----------- Helper Methods -----------
    private static int getIntInput(String prompt) {
        System.out.print(prompt);
        while (!scanner.hasNextInt()) {
            System.out.print("Please enter a valid number: ");
            scanner.next();
        }
        return scanner.nextInt();
    }

    private static String getStringInput(String prompt) {
        System.out.print(prompt);
        scanner.nextLine(); // Clear buffer
        return scanner.nextLine();
    }

    private static boolean getBooleanInput(String prompt) {
        System.out.print(prompt);
        while (!scanner.hasNextBoolean()) {
            System.out.print("Please enter true/false: ");
            scanner.next();
        }
        return scanner.nextBoolean();
    }
}
