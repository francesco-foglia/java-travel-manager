import model.Trip;
import service.DataManager;

import java.util.List;
import java.util.Scanner;

public class Main {
    private static DataManager dataManager = new DataManager();
    private static Scanner scanner = new Scanner(System.in);

    private static class OperationCancelledException extends Exception {
    }

    public static void main(String[] args) {
        System.out.println("Travel Manager Application Starting...");
        dataManager.loadData();

        boolean running = true;
        while (running) {
            printMenu();
            String input = scanner.nextLine();

            switch (input) {
                case "1":
                    listAllTrips();
                    break;
                case "2":
                    bookTrip();
                    break;
                case "3":
                    cancelBooking();
                    break;
                case "4":
                    addUser();
                    break;
                case "5":
                    dataManager.exportAvailableTrips();
                    break;
                case "0":
                    running = false;
                    dataManager.saveData();
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid command. Please try again.");
            }
        }
    }

    private static void printMenu() {
        System.out.println("\n--- Menu ---");
        System.out.println("1 - Visualizzare tutti i viaggi");
        System.out.println("2 - Prenotare un viaggio esistente");
        System.out.println("3 - Disdire la prenotazione di un viaggio");
        System.out.println("4 - Aggiungere nuovo utente");
        System.out.println("5 - Esportare un file con i viaggi disponibili");
        System.out.println("0 - Uscire dal programma");
        System.out.print("Select an operation: ");
    }

    private static void listAllTrips() {
        System.out.println("\n--- All Trips ---");
        List<Trip> trips = dataManager.getAllTrips();
        if (trips.isEmpty()) {
            System.out.println("No trips found.");
        } else {
            String format = "%-5s %-12s %-8s %-15s %-15s %-12s%n";
            System.out.printf(format, "ID", "Data", "Durata", "Partenza", "Arrivo", "Disponibile");
            System.out.println("---------------------------------------------------------------------------");
            for (Trip t : trips) {
                System.out.printf(format,
                        t.getId(),
                        t.getDate(),
                        t.getDuration(),
                        t.getDeparture(),
                        t.getArrival(),
                        t.getAvailable());
            }
        }
    }

    private static void bookTrip() {
        System.out.println("\n--- Book a Trip ---");
        System.out.println("(Enter 'b' to go back)");

        try {
            String tripId = prompt("Enter Trip ID: ");
            String date = prompt("Enter Date: ");
            String duration = prompt("Enter Duration: ");
            String departure = prompt("Enter Departure: ");
            String arrival = prompt("Enter Arrival: ");
            prompt("Enter Available (SI/NO): ");
            String userId = prompt("Enter User ID for booking: ");

            boolean success = dataManager.bookTrip(tripId, userId, date, duration, departure, arrival);
            if (!success) {
                System.out.println("Booking failed. Please check Trip ID and availability.");
            }
        } catch (OperationCancelledException e) {
            return;
        }
    }

    private static void cancelBooking() {
        System.out.println("\n--- Cancel Booking ---");
        System.out.println("(Enter 'b' to go back)");

        try {
            String bookingId = prompt("Enter Booking ID: ");

            boolean success = dataManager.cancelBooking(bookingId);
            if (!success) {
                System.out.println("Cancellation failed. Booking ID not found.");
            }
        } catch (OperationCancelledException e) {
            return;
        }
    }

    private static void addUser() {
        System.out.println("\n--- Add User ---");
        System.out.println("(Enter 'b' to go back)");

        try {
            String id = prompt("Enter ID: ");
            String name = prompt("Enter Name: ");
            String surname = prompt("Enter Surname: ");
            String birthDate = prompt("Enter Birth Date: ");
            String address = prompt("Enter Address: ");
            String docId = prompt("Enter Document ID: ");

            dataManager.addUser(id, name, surname, birthDate, address, docId);
        } catch (OperationCancelledException e) {
            return;
        }
    }

    private static String prompt(String message) throws OperationCancelledException {
        System.out.print(message);
        String input = scanner.nextLine();
        if ("b".equalsIgnoreCase(input)) {
            System.out.println("Operation cancelled.");
            throw new OperationCancelledException();
        }
        return input;
    }
}
