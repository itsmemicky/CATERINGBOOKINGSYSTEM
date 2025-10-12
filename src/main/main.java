/*
 * Moto Dealer Login and Registration System
 * With Admin Approval and 3 Login Attempts
 */
package main;

import config.config;
import java.util.Scanner;

public class main {

    public static void viewUser() {
        String userQuery = "SELECT * FROM tbl_users";
        String[] userHeaders = {"ID", "Name", "Email", "Address", "Contact Number", "Role", "Password", "Status"};
        String[] userColumns = {"u_id", "u_name", "u_email", "u_address", "u_contact", "u_role", "u_password", "u_status"};
        config conf = new config();
        conf.viewRecords(userQuery, userHeaders, userColumns);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        config db = new config();
        db.connectDB();
        int cont;

        do {
            System.out.println("====================================");
            System.out.println("     WELCOME TO CATERING BOOKING SYSTEM  ");
            System.out.println("====================================");
            System.out.println("1. Log in");
            System.out.println("2. Register");
            System.out.println("3. Exit");
            System.out.print("Enter Your Choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1: // LOGIN
                    System.out.print("Enter User Email: ");
                    String ema = sc.next();
                    System.out.print("Enter Password: ");
                    String pas = sc.next();

                    int att = 0;
                    boolean logged = false;

                    while (att < 3) {
                        String qry = "SELECT * FROM tbl_users WHERE u_email = ? AND u_password = ?";
                        java.util.List<java.util.Map<String, Object>> result = db.fetchRecords(qry, ema, pas);

                        if (result.isEmpty()) {
                            att++;
                            int remain = 3 - att;
                            if (remain > 0) {
                                System.out.println("INVALID CREDENTIALS. ATTEMPTS LEFT: " + remain);
                                System.out.print("Enter User Email: ");
                                ema = sc.next();
                                System.out.print("Enter Password: ");
                                pas = sc.next();
                            } else {
                                System.out.println("TOO MANY ATTEMPTS. EXITING SYSTEM...");
                                return;
                            }
                        } else {
                            java.util.Map<String, Object> user = result.get(0);
                            String stat = user.get("u_status").toString();
                            String role = user.get("u_role").toString();

                            if (stat.equalsIgnoreCase("Pending")) {
                                System.out.println("Account is Pending. Please wait for Admin Approval!");
                                break;
                            } else {
                                System.out.println("LOGIN SUCCESS!");
                                logged = true;

                                if (role.equalsIgnoreCase("Admin")) {
                                    System.out.println("\n===== Admin DASHBOARD =====");
                                    System.out.println("Welcome Admin!");
                                    System.out.println("1. Approve User Accounts");
                                    System.out.print("Enter your Choice: ");
                                    int respo = sc.nextInt();

                                    switch (respo) {
                                     

                                        case 1:
                                            viewUser();
                                            System.out.print("Enter ID to Approve: ");
                                            int ids = sc.nextInt();
                                            String sql = "UPDATE tbl_users SET u_status = ? WHERE u_id = ?";
                                            db.updateRecord(sql, "Approved", ids);
                                            System.out.println("Account Approved!");
                                            break;

                                        default:
                                            System.out.println("Invalid choice!");
                                    }

                                } else if (role.equalsIgnoreCase("Customer")) {
                                    System.out.println("\n===== STAFF DASHBOARD =====");
                                    System.out.println("Welcome STAFF!");
                                    System.out.println("1");
                                }
                                break;
                            }
                        }
                    }
                    break;

                case 2: // REGISTER
                    System.out.print("Enter Name: ");
                    String name = sc.next();
                    System.out.print("Enter Email: ");
                    String email = sc.next();

                    // Check if email already exists
                    while (true) {
                        String qry = "SELECT * FROM tbl_users WHERE u_email = ?";
                        java.util.List<java.util.Map<String, Object>> result = db.fetchRecords(qry, email);

                        if (result.isEmpty()) {
                            break;
                        } else {
                            System.out.print("Email already exists, Enter another Email: ");
                            email = sc.next();
                        }
                    }

                    System.out.print("Enter Contact Number: ");
                    String contact = sc.next();
                    System.out.print("Enter Address: ");
                    String address = sc.next();

                    System.out.print("Enter Role (1 - Admin / 2 - Staff): ");
                    int type = sc.nextInt();
                    while (type > 2 || type < 1) {
                        System.out.print("Invalid, choose between 1 & 2 only: ");
                        type = sc.nextInt();
                    }

                    String role = (type == 1) ? "Admin" : "Staff";

                    System.out.print("Enter Password: ");
                    String pass = sc.next();

                    String sql = "INSERT INTO tbl_users(u_name, u_email, u_address, u_contact, u_role, u_password, u_status) VALUES (?, ?, ?, ?, ?, ?, ?)";
                    db.addRecord(sql, name, email, address, contact, role, pass, "Pending");

                    System.out.println("Registration Successful!.");
                    break;

                case 3:
                    System.exit(0);
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

            System.out.print("Do you want to continue? (Y/N): ");
            cont = sc.next().charAt(0);

        } while (cont == 'Y' || cont == 'y');

        System.out.println("Thank you! Program ended.");
    }
}
