/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Main;


import Config.Config;
import java.util.Scanner;


public class Admin {
    Scanner input = new Scanner(System.in);
    Config conf = new Config();
     public static void viewMovies() {
        String votersQuery = "SELECT * FROM Movies";
        String[] votersHeaders = {"ID", "Movie Title", "Genre", "Duration", "Price",
            "Rating", "Show_Date", "Show_time"};
        String[] votersColumns = {"Movie_Id", "Title", "Genre", "Duration", "Price", 
            "Rating", "Show_Date", "Show_time"};
        Config conf = new Config();
        conf.viewRecords(votersQuery, votersHeaders, votersColumns);
    }
      public static void viewUser() {
        String votersQuery = "SELECT * FROM User";
        String[] votersHeaders = {"ID,", "Name", "Phone", "Status", "Type"};
        String[] votersColumns = {"User_Id", "Name", "Phone", "Status", "Type"};
        Config conf = new Config();
        conf.viewRecords(votersQuery, votersHeaders, votersColumns);
    }
      public static void viewBookings(){
          String votersQuery = "SELECT * FROM Booking";
        String[] votersHeaders = {"BookingID,", "Tickets", "Seat_No.", "Booking_Date", "Payment_Status"};
        String[] votersColumns = {"Booking_id", "Tickets", "Seat_No", "Booking_Date", "Payment_Status"};
        Config conf = new Config();
        conf.viewRecords(votersQuery, votersHeaders, votersColumns);
      }
      
  public void Admin(){
    while(true){
        System.out.println("\n=== ADMIN DASHBOARD ===");
        System.out.println("1. Approve Account");
        System.out.println("2. Add Movie");
        System.out.println("3. Update Movie");
        System.out.println("4. Delete Movie");
        System.out.println("5. View All Movies");
        System.out.println("6. View All Bookings");
        System.out.println("7. Logout");

        int resp = -1;
        int attempts = 3;
        while(attempts > 0){
            System.out.print("Choice: ");
            try{
                resp = Integer.parseInt(input.nextLine());
                if(resp >= 1 && resp <= 7) break;
                else System.out.println(" Enter a number between 1-7");
            }catch(Exception e){
                System.out.println(" Invalid input.");
            }
            attempts--;
        }
        if(attempts == 0) {
            System.out.println("Too many invalid attempts. Returning to main menu...");
            return;
        }

        switch(resp){
            case 1: 
                viewUser();
                attempts = 3;
                int u_id = -1;
                while(attempts > 0){
                    System.out.print("Enter User ID to Approve: ");
                    try{
                        u_id = Integer.parseInt(input.nextLine());
                        break;
                    }catch(Exception e){
                        attempts--;
                        System.out.println("Invalid input. Attempts left: " + attempts);
                    }
                }
                if(u_id == -1) break;
                String sql = "UPDATE User SET Status = ? WHERE User_Id = ?";
                conf.updateRecord(sql, "Approved", u_id);
                System.out.println(" Account Approved!");
                break;

            case 2: 
                System.out.println("=== Movie Panel ===");
                System.out.print("Enter Movie Title: ");
                String title = input.nextLine();
                System.out.print("Enter Genre: ");
                String genre = input.nextLine();
                System.out.print("Enter Duration (Hour/minutes): ");
                String duration = input.nextLine();

                attempts = 3;
                Double price = null;
                while(attempts > 0){
                    try{
                        System.out.print("Enter Price: ");
                        price = Double.parseDouble(input.nextLine());
                        break;
                    }catch(Exception e){
                        attempts--;
                        System.out.println("Invalid input. Attempts left: " + attempts);
                    }
                }
                if(price == null) break;

                System.out.print("Enter Rating: ");
                String rating = input.nextLine();
                System.out.print("Enter Show Date (YYYY-MM-DD): ");
                String showDate = input.nextLine();
                System.out.print("Enter Show Time (HH:MM:SS): ");
                String showTime = input.nextLine();

                String addMovie = "INSERT INTO Movies (Title, Genre, Duration, Price, Rating, Show_Date, Show_Time) VALUES (?, ?, ?, ?, ?, ?, ?)";
                conf.addRecord(addMovie, title, genre, duration, price, rating, showDate, showTime);
                System.out.println("Movie Added Successfully!");
                break;

            case 3: 
                viewMovies();
                attempts = 3;
                int movieId = -1;
                while(attempts > 0){
                    System.out.print("Enter Movie ID to Update: ");
                    try{
                        movieId = Integer.parseInt(input.nextLine());
                        break;
                    }catch(Exception e){
                        attempts--;
                        System.out.println("Invalid input. Attempts left: " + attempts);
                    }
                }
                if(movieId == -1) break;

                System.out.print("Enter Movie Title: ");
                title = input.nextLine();
                System.out.print("Enter Genre: ");
                genre = input.nextLine();
                System.out.print("Enter Duration (minutes): ");
                duration = input.nextLine();

                attempts = 3;
                price = null;
                while(attempts > 0){
                    try{
                        System.out.print("Enter Price: ");
                        price = Double.parseDouble(input.nextLine());
                        break;
                    }catch(Exception e){
                        attempts--;
                        System.out.println("⚠️ Invalid input. Attempts left: " + attempts);
                    }
                }
                if(price == null) break;

                System.out.print("Enter Rating: ");
                rating = input.nextLine();
                System.out.print("Enter Show Date (YYYY-MM-DD): ");
                showDate = input.nextLine();
                System.out.print("Enter Show Time (HH:MM:SS): ");
                showTime = input.nextLine();

                String updateMovie = "UPDATE Movies SET Title=?, Genre=?, Duration=?, Price=?, Rating=?, Show_Date=?, Show_Time=? WHERE Movie_Id=?";
                conf.updateRecord(updateMovie, title, genre, duration, price, rating, showDate, showTime, movieId);
                System.out.println("✅ Movie Updated Successfully!");
                break;

            case 4: 
                viewMovies();
                attempts = 3;
                int delId = -1;
                while(attempts > 0){
                    System.out.print("Enter Movie ID to Delete: ");
                    try{
                        delId = Integer.parseInt(input.nextLine());
                        break;
                    }catch(Exception e){
                        attempts--;
                        System.out.println("Invalid input. Attempts left: " + attempts);
                    }
                }
                if(delId == -1) break;
                String m_delete = "DELETE FROM Movies WHERE Movie_Id=?";
                conf.deleteRecord(m_delete, delId);
                System.out.println("Movie Deleted Successfully!");
                break;

            case 5:
                viewMovies();
                break;

            case 6:
                viewBookings();
                break;

            case 7:
                System.out.println("Logging out...");
                return;

            default:
                System.out.println("⚠️ Invalid Choice. Try again.");
        }
    }
}

    }
