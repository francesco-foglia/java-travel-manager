# Travel Manager Application

## Description
This is a Java CLI application for managing travel bookings. It allows users to view trips, book trips, cancel bookings, add users, and export available trips.

## Features
1. **View all trips**: Displays a list of all trips with their details and availability.
2. **Book a trip**: Allows a user to book an available trip.
3. **Cancel booking**: Allows canceling an existing booking.
4. **Add user**: Adds a new user to the system.
5. **Export available trips**: Exports currently available trips to a CSV file named with the current date.


## Navigation
- **Main Menu**: Enter `0` to save data and exit the application.
- **Sub-menus**: Enter `b` (or `B`) at any input prompt to cancel the current operation and return to the main menu.

## Setup and Execution

### Prerequisites
- Java JDK installed (version 8 or higher).

### Configuration
The application requires three CSV files in the root directory:
- `utenti.csv`
- `viaggi.csv`
- `prenotazioni.csv`

Ensure these files are present before running the application.

### How to Compile and Run
1. Open a terminal in the project root directory.
2. Create an output directory (if not exists):
   ```bash
   mkdir out
   ```
3. Compile the source code:
   ```bash
   javac -d out src/model/*.java src/service/*.java src/Main.java
   ```
4. Run the application:
   ```bash
   java -cp out Main
   ```

### How to Generate a JAR
To package the application into a JAR file:
1. Compile the code as shown above.
2. Run the jar command:
   ```bash
   jar cfe TravelManager.jar Main -C out .
   ```
3. Run the JAR:
   ```bash
   java -jar TravelManager.jar
   ```

## Project Structure
- `src/model`: Contains data models (User, Trip, Booking).
- `src/service`: Contains DataManager for CSV handling and logic.
- `src/Main.java`: Main entry point and CLI menu.
