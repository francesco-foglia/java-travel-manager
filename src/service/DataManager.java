package service;

import model.Booking;
import model.Trip;
import model.User;

import java.io.*;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class DataManager {
    private List<User> users = new ArrayList<>();
    private List<Trip> trips = new ArrayList<>();
    private List<Booking> bookings = new ArrayList<>();

    private final String usersFile = "utenti.csv";
    private final String tripsFile = "viaggi.csv";
    private final String bookingsFile = "prenotazioni.csv";

    public void loadData() {
        loadUsers();
        loadTrips();
        loadBookings();
    }

    private void loadUsers() {
        try (BufferedReader br = new BufferedReader(new FileReader(usersFile))) {
            String line;
            br.readLine();
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(";");
                if (parts.length >= 6) {
                    users.add(new User(parts[0], parts[1], parts[2], parts[3], parts[4], parts[5]));
                }
            }
        } catch (IOException e) {
            System.out.println("Error loading users: " + e.getMessage());
        }
    }

    private void loadTrips() {
        try (BufferedReader br = new BufferedReader(new FileReader(tripsFile))) {
            String line;
            br.readLine();
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(";");
                if (parts.length >= 6) {
                    trips.add(new Trip(parts[0], parts[1], parts[2], parts[3], parts[4], parts[5]));
                }
            }
        } catch (IOException e) {
            System.out.println("Error loading trips: " + e.getMessage());
        }
    }

    private void loadBookings() {
        try (BufferedReader br = new BufferedReader(new FileReader(bookingsFile))) {
            String line;
            br.readLine();
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(";");
                if (parts.length >= 3) {
                    bookings.add(new Booking(parts[0], parts[1], parts[2]));
                }
            }
        } catch (IOException e) {
            System.out.println("Error loading bookings: " + e.getMessage());
        }
    }

    public List<Trip> getAllTrips() {
        return trips;
    }

    public List<Trip> getAvailableTrips() {
        return trips.stream()
                .filter(t -> "SI".equalsIgnoreCase(t.getAvailable()))
                .collect(Collectors.toList());
    }

    public boolean bookTrip(String tripId, String userId, String date, String duration, String departure,
            String arrival) {

        Trip trip = trips.stream().filter(t -> t.getId().equals(tripId)).findFirst().orElse(null);
        if (trip == null) {
            System.out.println("Trip not found.");
            return false;
        }

        if (!"SI".equalsIgnoreCase(trip.getAvailable())) {
            System.out.println("Trip not available.");
            return false;
        }

        if (!trip.getDate().equals(date)) {
            System.out.println("Incorrect date. Expected: " + trip.getDate());
            return false;
        }
        if (!trip.getDuration().equals(duration)) {
            System.out.println("Incorrect duration. Expected: " + trip.getDuration());
            return false;
        }
        if (!trip.getDeparture().equalsIgnoreCase(departure)) {
            System.out.println("Incorrect departure. Expected: " + trip.getDeparture());
            return false;
        }
        if (!trip.getArrival().equalsIgnoreCase(arrival)) {
            System.out.println("Incorrect arrival. Expected: " + trip.getArrival());
            return false;
        }

        trip.setAvailable("NO");

        int maxId = bookings.stream()
                .mapToInt(b -> Integer.parseInt(b.getId()))
                .max().orElse(0);
        String newBookingId = String.valueOf(maxId + 1);

        bookings.add(new Booking(newBookingId, tripId, userId));
        System.out.println("Booking successful. Booking ID: " + newBookingId);
        return true;
    }

    public boolean cancelBooking(String bookingId) {
        Booking booking = bookings.stream().filter(b -> b.getId().equals(bookingId)).findFirst().orElse(null);
        if (booking == null) {
            System.out.println("Booking not found.");
            return false;
        }

        Trip trip = trips.stream().filter(t -> t.getId().equals(booking.getTripId())).findFirst().orElse(null);
        if (trip != null) {
            trip.setAvailable("SI");
        }

        bookings.remove(booking);
        System.out.println("Booking cancelled.");
        return true;
    }

    public void addUser(String id, String firstName, String lastName, String birthDate, String address, String docId) {
        if (users.stream().anyMatch(u -> u.getId().equals(id))) {
            System.out.println("User ID already exists.");
            return;
        }
        users.add(new User(id, firstName, lastName, birthDate, address, docId));
        System.out.println("User added.");
    }

    public void exportAvailableTrips() {
        String dateStr = LocalDate.now().format(DateTimeFormatter.ofPattern("dd_MM_yyyy"));
        String filename = "viaggi_" + dateStr + ".csv";

        try (PrintWriter pw = new PrintWriter(new FileWriter(filename))) {
            pw.println("ID;Data;Durata;Partenza;Arrivo");
            for (Trip t : getAvailableTrips()) {
                pw.println(t.getId() + ";" + t.getDate() + ";" + t.getDuration() + ";" + t.getDeparture() + ";"
                        + t.getArrival());
            }
            System.out.println("Exported to " + filename);
        } catch (IOException e) {
            System.out.println("Error exporting: " + e.getMessage());
        }
    }

    public void saveData() {
        saveUsers();
        saveTrips();
        saveBookings();
    }

    private void saveUsers() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(usersFile))) {
            pw.println("ID;Nome;Cognome;Data di nascita;Indirizzo;Documento ID");
            for (User u : users) {
                pw.println(u.toCSV());
            }
        } catch (IOException e) {
            System.out.println("Error saving users: " + e.getMessage());
        }
    }

    private void saveTrips() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(tripsFile))) {
            pw.println("ID;Data;Durata;Partenza;Arrivo;Disponibile");
            for (Trip t : trips) {
                pw.println(t.toCSV());
            }
        } catch (IOException e) {
            System.out.println("Error saving trips: " + e.getMessage());
        }
    }

    private void saveBookings() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(bookingsFile))) {
            pw.println("ID;ID Viaggio;ID Utente");
            for (Booking b : bookings) {
                pw.println(b.toCSV());
            }
        } catch (IOException e) {
            System.out.println("Error saving bookings: " + e.getMessage());
        }
    }
}
