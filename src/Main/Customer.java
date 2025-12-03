package Main;

import Config.Config;
import java.util.Scanner;

public class Customer {

    public static void viewMovies() {
        String votersQuery = "SELECT * FROM Movies";
        String[] votersHeaders = {"ID", "Movie Title", "Genre", "Duration", "Price",
            "Rating", "Show_Date", "Show_time"};
        String[] votersColumns = {"Movie_Id", "Title", "Genre", "Duration", "Price",
            "Rating", "Show_Date", "Show_time"};
        Config conf = new Config();
        conf.viewRecords(votersQuery, votersHeaders, votersColumns);
    }

    public void Customer() {
        Scanner input = new Scanner(System.in);
        Config conf = new Config();

        while(true) {
            int attempts = 0;
            int choice = -1;

            
            while(attempts < 3) {
                System.out.println("===Customer Menu===");
                System.out.println("1. View Available Movies");
                System.out.println("2. Book a Movie");
                System.out.println("3. View My Bookings");
                System.out.println("4. Cancel Booking");
                System.out.println("5. Logout");
                System.out.print("Enter Choice: ");
                if(input.hasNextInt()) {
                    choice = input.nextInt();
                    input.nextLine();
                    if(choice >= 1 && choice <= 5) break;
                    else System.out.println("Choice must be between 1 and 5.");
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
                    viewMovies();

                    int movieId = -1, userId = -1, tickets = -1, seat = -1;

                
                    attempts = 0;
                    while(attempts < 3) {
                        System.out.print("Enter Movie ID to Book: ");
                        if(input.hasNextInt()) {
                            movieId = input.nextInt();
                            input.nextLine();
                            if(movieId > 0) break;
                            else System.out.println("Movie ID must be positive.");
                        } else {
                            System.out.println("Invalid input. Enter a number.");
                            input.nextLine();
                        }
                        attempts++;
                    }
                    if(attempts == 3) break;

                    attempts = 0;
                    while(attempts < 3) {
                        System.out.print("Enter Your User ID: ");
                        if(input.hasNextInt()) {
                            userId = input.nextInt();
                            input.nextLine();
                            if(userId > 0) break;
                            else System.out.println("User ID must be positive.");
                        } else {
                            System.out.println("Invalid input. Enter a number.");
                            input.nextLine();
                        }
                        attempts++;
                    }
                    if(attempts == 3) break;

                   
                    attempts = 0;
                    while(attempts < 3) {
                        System.out.print("Enter number of tickets: ");
                        if(input.hasNextInt()) {
                            tickets = input.nextInt();
                            input.nextLine();
                            if(tickets > 0) break;
                            else System.out.println("Tickets must be positive.");
                        } else {
                            System.out.println("Invalid input. Enter a number.");
                            input.nextLine();
                        }
                        attempts++;
                    }
                    if(attempts == 3) break;

                   
                    attempts = 0;
                    while(attempts < 3) {
                        System.out.print("Enter seat number: ");
                        if(input.hasNextInt()) {
                            seat = input.nextInt();
                            input.nextLine();
                            if(seat > 0) break;
                            else System.out.println("Seat number must be positive.");
                        } else {
                            System.out.println("Invalid input. Enter a number.");
                            input.nextLine();
                        }
                        attempts++;
                    }
                    if(attempts == 3) break;

                   
                    String booking_date = "Pending";
                    String payment_status = "Unpaid";
                    String sql = "INSERT INTO Booking (User_Id, Movie_Id, Tickets, Seat_No, Booking_Date, Payment_Status) "
                               + "VALUES (?, ?, ?, ?, ?, ?)";
                    conf.addRecord(sql, userId, movieId, tickets, seat, booking_date, payment_status);
                    System.out.println("✅ Booking Successful! Status: Pending Approval & Unpaid");
                    break;

                case 3: 
                    attempts = 0;
                    userId = -1;
                    while(attempts < 3) {
                        System.out.print("Enter Your User ID: ");
                        if(input.hasNextInt()) {
                            userId = input.nextInt();
                            input.nextLine();
                            if(userId > 0) break;
                            else System.out.println("User ID must be positive.");
                        } else {
                            System.out.println("Invalid input. Enter a number.");
                            input.nextLine();
                        }
                        attempts++;
                    }
                    if(attempts == 3) break;

                    String viewMyBookings = "SELECT Booking.Booking_Id, Movies.Title AS Movie_Title, Booking.Tickets, "
                                          + "Booking.Seat_No, Booking.Payment_Status, Booking.Booking_Date "
                                          + "FROM Booking INNER JOIN Movies ON Booking.Movie_Id = Movies.Movie_Id "
                                          + "WHERE Booking.User_Id = " + userId;

                    String[] headers = {"Booking ID", "Movie Title", "Tickets", "Seat Number", "Payment Status", "Booking Date"};
                    String[] columns = {"Booking_Id", "Movie_Title", "Tickets", "Seat_No", "Payment_Status", "Booking_Date"};

                    conf.viewRecords(viewMyBookings, headers, columns);
                    break;

                case 4: 
                    attempts = 0;
                    userId = -1;
                    while(attempts < 3) {
                        System.out.print("Enter Your User ID: ");
                        if(input.hasNextInt()) {
                            userId = input.nextInt();
                            input.nextLine();
                            if(userId > 0) break;
                            else System.out.println("User ID must be positive.");
                        } else {
                            System.out.println("Invalid input. Enter a number.");
                            input.nextLine();
                        }
                        attempts++;
                    }
                    if(attempts == 3) break;

                    String showBookings = "SELECT Booking_Id, Movie_Id, Tickets, Seat_No, Payment_Status, Booking_Date "
                                        + "FROM Booking WHERE User_Id = " + userId;

                    String[] h2 = {"Booking ID", "Movie ID", "Tickets", "Seat Number", "Payment Status", "Booking Date"};
                    String[] c2 = {"Booking_Id", "Movie_Id", "Tickets", "Seat_No", "Payment_Status", "Booking_Date"};

                    conf.viewRecords(showBookings, h2, c2);

                    attempts = 0;
                    int cancelId = -1;
                    while(attempts < 3) {
                        System.out.print("Enter Booking ID to Cancel: ");
                        if(input.hasNextInt()) {
                            cancelId = input.nextInt();
                            input.nextLine();
                            if(cancelId > 0) break;
                            else System.out.println("Booking ID must be positive.");
                        } else {
                            System.out.println("Invalid input. Enter a number.");
                            input.nextLine();
                        }
                        attempts++;
                    }
                    if(attempts == 3) break;

                    String deleteSql = "DELETE FROM Booking WHERE Booking_Id = " + cancelId + " AND User_Id = " + userId;
                    conf.addRecord(deleteSql);
                    System.out.println("Booking Cancelled Successfully!");
                    break;

                case 5: 
                    return;

                default:
                    System.out.println("Invalid Choice. Try again.");
            }
        }
    }
}
