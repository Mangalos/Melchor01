package Main;

import Config.Config;
import java.time.LocalDate;
import java.util.Scanner;

public class Cashier {
    Scanner input = new Scanner(System.in);
    Config conf = new Config();

    public static void viewPendingBookings() {
        String query = "SELECT Booking.Booking_Id, User.Name, Movies.Title, Booking.Tickets, Booking.Seat_No, Booking.Booking_Date, Booking.Payment_Status " +
                       "FROM Booking " +
                       "INNER JOIN User ON Booking.User_Id = User.User_Id " +
                       "INNER JOIN Movies ON Booking.Movie_Id = Movies.Movie_Id " +
                       "WHERE Payment_Status = 'Unpaid'";

        String[] headers = {"Booking ID", "Customer", "Movie", "Tickets", "Seat No", "Booking Date", "Payment Status"};
        String[] columns = {"Booking_Id", "Name", "Title", "Tickets", "Seat_No", "Booking_Date", "Payment_Status"};

        Config conf = new Config();
        conf.viewRecords(query, headers, columns);
    }

    public static void viewMovies() {
        String query = "SELECT * FROM Movies";
        String[] headers = {"ID", "Movie Title", "Genre", "Duration", "Price", "Rating", "Show_Date", "Show_Time"};
        String[] columns = {"Movie_Id", "Title", "Genre", "Duration", "Price", "Rating", "Show_Date", "Show_Time"};
        Config conf = new Config();
        conf.viewRecords(query, headers, columns);
    }

    public void Cashier() {
        while (true) {
            int attempts = 0;
            int choice = -1;

            
            while(attempts < 3) {
                System.out.println("\n==== CASHIER DASHBOARD ====");
                System.out.println("1. View Movies");
                System.out.println("2. Approve & Pay Booking");
                System.out.println("3. View All Bookings");
                System.out.println("4. Logout");
                System.out.print("Enter Choice: ");

                if(input.hasNextInt()) {
                    choice = input.nextInt();
                    input.nextLine();
                    if(choice >= 1 && choice <= 4) break;
                    else System.out.println("Choice must be between 1 and 4.");
                } else {
                    System.out.println("Invalid input. Enter a number.");
                    input.nextLine();
                }
                attempts++;
            }
            if(attempts == 3) {
                System.out.println("Too many invalid attempts. Returning to main menu.");
                return;
            }

            switch(choice) {
                case 1: 
                    viewMovies();
                    break;

                case 2: 
                    System.out.println("\n=== Pending Bookings ===");
                    viewPendingBookings();

                    int bookingId = -1;
                    attempts = 0;
                    while(attempts < 3) {
                        System.out.print("\nEnter Booking ID to Approve: ");
                        if(input.hasNextInt()) {
                            bookingId = input.nextInt();
                            input.nextLine();
                            if(bookingId > 0) break;
                            else System.out.println("Booking ID must be positive.");
                        } else {
                            System.out.println("Invalid input. Enter a number.");
                            input.nextLine();
                        }
                        attempts++;
                    }
                    if(attempts == 3) break;

                    String booking_date = LocalDate.now().toString();
                    String payment_status = "Paid";

                    String sql = "UPDATE Booking SET Booking_Date = ?, Payment_Status = ? WHERE Booking_Id = ?";
                    conf.addRecord(sql, booking_date, payment_status, bookingId);

                    System.out.println("Booking Approved & Payment Status Set to PAID!");
                    break;

                case 3: 
                    String viewAll = "SELECT * FROM Booking";
                    String[] h = {"Booking ID", "User ID", "Movie ID", "Tickets", "Seat No", "Booking Date", "Payment Status"};
                    String[] c = {"Booking_Id", "User_Id", "Movie_Id", "Tickets", "Seat_No", "Booking_Date", "Payment_Status"};
                    conf.viewRecords(viewAll, h, c);
                    break;

                case 4: 
                    System.out.println("Logging out...");
                    return;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }
}
