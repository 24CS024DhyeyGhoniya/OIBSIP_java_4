import java.util.*;

class Reservation {
    String passengerName;
    String trainName;
    int trainNumber;
    String classType;
    String journeyDate;
    String departureStation;
    String arrivalStation;
    String pnr;

    public Reservation(String passengerName, int trainNumber, String trainName, String classType,
                       String journeyDate, String departureStation, String arrivalStation, String pnr) {
        this.passengerName = passengerName;
        this.trainNumber = trainNumber;
        this.trainName = trainName;
        this.classType = classType;
        this.journeyDate = journeyDate;
        this.departureStation = departureStation;
        this.arrivalStation = arrivalStation;
        this.pnr = pnr;
    }
}

public class OnlineReservationSystem {
    static Scanner scanner = new Scanner(System.in);
    static String validUsername = "admin";
    static String validPassword = "1234";
    static List<Reservation> reservationsList = new ArrayList<>();

    public static void main(String[] args) {
        if (authenticateUser ()) {
            int userChoice;
            do {
                displayMenu();
                userChoice = scanner.nextInt();
                scanner.nextLine(); // consume newline

                switch (userChoice) {
                    case 1:
                        createReservation();
                        break;
                    case 2:
                        removeReservation();
                        break;
                    case 3:
                        displayAllReservations();
                        break;
                    case 4:
                        System.out.println("Thank you for using the Online Reservation System. Goodbye!");
                        break;
                    default:
                        System.out.println("Oops! That's not a valid option. Please try again.");
                }
            } while (userChoice != 4);
        } else {
            System.out.println("Login failed. Please check your credentials and try again.");
        }
    }

    public static boolean authenticateUser () {
        System.out.println("--- LOGIN ---");
        System.out.print("Username: ");
        String username = scanner.nextLine();
        System.out.print("Password: ");
        String password = scanner.nextLine();

        return username.equals(validUsername) && password.equals(validPassword);
    }

    public static void displayMenu() {
        System.out.println("\n--- ONLINE RESERVATION SYSTEM ---");
        System.out.println("1. Make a Reservation");
        System.out.println("2. Cancel a Reservation");
        System.out.println("3. View All Reservations");
        System.out.println("4. Exit");
        System.out.print("Please enter your choice: ");
    }

    public static void createReservation() {
        System.out.println("\n--- MAKE A RESERVATION ---");
        System.out.print("Enter Passenger Name: ");
        String passengerName = scanner.nextLine();
        System.out.print("Enter Train Number: ");
        int trainNumber = scanner.nextInt();
        scanner.nextLine(); // consume newline
        System.out.print("Enter Train Name: ");
        String trainName = scanner.nextLine();
        System.out.print("Enter Class Type (Sleeper/AC/General): ");
        String classType = scanner.nextLine();
        System.out.print("Enter Date of Journey (DD-MM-YYYY): ");
        String journeyDate = scanner.nextLine();
        System.out.print("Enter Departure Station: ");
        String departureStation = scanner.nextLine();
        System.out.print("Enter Arrival Station: ");
        String arrivalStation = scanner.nextLine();
        String pnr = "PNR" + (reservationsList.size() + 1);

        Reservation newReservation = new Reservation(passengerName, trainNumber, trainName, classType, journeyDate, departureStation, arrivalStation, pnr);
        reservationsList.add(newReservation);

        System.out.println("Reservation successful! Your PNR is: " + pnr);
    }

    public static void removeReservation() {
        System.out.println("\n--- CANCEL A RESERVATION ---");
        System.out.print("Please enter your PNR Number: ");
        String pnr = scanner.nextLine();
        Reservation reservationToCancel = null;

        for (Reservation reservation : reservationsList) {
            if (reservation.pnr.equalsIgnoreCase(pnr)) {
                reservationToCancel = reservation;
                break;
            }
        }

        if (reservationToCancel != null) {
            System.out.println("Reservation found for: " + reservationToCancel.passengerName + ", Train: " + reservationToCancel.trainName);
            System.out.print("Do you want to confirm cancellation? (yes/no): ");
            String confirmation = scanner.nextLine();
            if (confirmation.equalsIgnoreCase("yes")) {
                reservationsList.remove(reservationToCancel);
                System.out.println("Your reservation has been successfully cancelled.");
            } else {
                System.out.println("Cancellation process aborted.");
            }
        } else {
            System.out.println("Sorry, no reservation found with the provided PNR.");
        }
    }

    public static void displayAllReservations() {
        System.out.println("\n--- ALL RESERVATIONS ---");
        if (reservationsList.isEmpty()) {
            System.out.println("No reservations found at the moment.");
        } else {
            for (Reservation reservation : reservationsList) {
                System.out.println("PNR: " + reservation.pnr + " | Name: " + reservation.passengerName + 
                                   " | Train: " + reservation.trainName + " | Date: " + reservation.journeyDate + 
                                   " | From: " + reservation.departureStation + " | To: " + reservation.arrivalStation);
            }
        }
    }
}
