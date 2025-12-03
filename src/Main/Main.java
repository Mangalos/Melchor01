package Main;

import Config.Config;
import java.util.Scanner;

public class Main { 
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Config conf = new Config();
        conf.connectDB();
        String respo;

        do{
            System.out.println("\n---WELCOME TO THE SYSTEM---");
            System.out.println("=== Cinema Booking System ===");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("0. Exit");
            System.out.print("Enter Choice: ");

            int choice = input.nextInt();
            input.nextLine();

            switch(choice){
                case 1:
                    System.out.println("=== Registration ===");
                    System.out.print("Enter Name: ");
                    String c_name = input.nextLine();

                   
                    String c_email;
                    int attempt = 3;
                    while (true) {
                        System.out.print("Enter Email: ");
                        c_email = input.next();

                        String qry = "SELECT * FROM User WHERE Email = ?";
                        java.util.List<java.util.Map<String, Object>> result = conf.fetchRecords(qry, c_email);

                        if(result.isEmpty()){
                            break;
                        } else {
                            attempt--;
                            if(attempt == 0){
                                System.out.println("Too many attempts. Returning to menu.");
                                return;
                            }
                            System.out.println("Email already exists. Attempts left: " + attempt);
                        }
                    }

                    System.out.print("Enter Phone number: ");
                    String c_phone = input.next();

                   
                    int u_type = 0;
                    attempt = 3;
                    while(attempt > 0){
                        System.out.println("\nUser Type:");
                        System.out.println("1. Admin");
                        System.out.println("2. Customer");
                        System.out.println("3. Cashier");
                        System.out.print("Enter Choice: ");
                        u_type = input.nextInt();

                        if(u_type >= 1 && u_type <= 3){
                            break;
                        } else {
                            attempt--;
                            System.out.println("Invalid input. Attempts left: " + attempt);
                        }
                    }
                    if(attempt == 0){
                        System.out.println("Too many invalid attempts. Returning to main menu.");
                        break;
                    }

                    String tp = (u_type == 1) ? "Admin" : (u_type == 2) ? "Customer" : "Cashier";
                    
                    input.nextLine();
                    System.out.print("Enter Password: ");
                    String c_password = input.nextLine();
                    String hashedPassword = conf.hashPassword(c_password);

                    String c_qry = "INSERT INTO User (Name, Email, Phone, Status, Type, Password) VALUES (?, ?, ?, ?, ?, ?)";
                    conf.addRecord(c_qry, c_name, c_email, c_phone, "Pending", tp, hashedPassword);

                    System.out.println("Registration Successful. Waiting for admin approval.");
                    break;

                case 2:
                    System.out.println("=== Login Panel ===");

                    attempt = 3;
                    while(attempt > 0){
                        System.out.print("Enter Email: ");
                        String log_email = input.next();
                        System.out.print("Enter Password: ");
                        String log_pass = input.next();
                        input.nextLine();

                        String hashedPass = conf.hashPassword(log_pass);
                        String qry2 = "SELECT * FROM User WHERE Email = ? AND Password = ?";
                        java.util.List<java.util.Map<String, Object>> loginResult = conf.fetchRecords(qry2, log_email, hashedPass);

                        if(loginResult.isEmpty()){
                            attempt--;
                            System.out.println("❌ INVALID CREDENTIALS. Attempts left: " + attempt);
                        } else {
                            java.util.Map<String, Object> user = loginResult.get(0);
                            String u_status = user.get("Status").toString();
                            String type = user.get("Type").toString();

                            if(u_status.equals("Pending")){
                                System.out.println("Your account is still pending approval.");
                                break;
                            } else {
                                System.out.println("Login successful. Welcome " + user.get("Name") + "!");
                                if(type.equals("Admin")){
                                    new Admin().Admin();
                                } else if(type.equals("Customer")){
                                    new Customer().Customer();
                                } else if(type.equals("Cashier")){
                                    new Cashier().Cashier();
                                }
                                break;
                            }
                        }
                        if(attempt == 0){
                            System.out.println("Too many attempts. Returning to main menu.");
                        }
                    }
                    break;

                case 0:
                    System.out.println("Exiting...");
                    input.close();
                    System.exit(0);
                    break;

                default:
                    System.out.println("Invalid Choice. Try again.");
            }

            System.out.print("\nDo you want to continue? (y/n): ");
            respo = input.next();

        } while(respo.equalsIgnoreCase("y"));
    }
}
