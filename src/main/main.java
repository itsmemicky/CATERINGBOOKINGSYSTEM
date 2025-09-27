/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package main;

import config.config;
import java.util.Scanner;

/**
 *
 * @author ashla
 */
public class main {
    
    

    
    public static void viewCitizens() {  //5. dri nga part mao ni katong ma view after nimo input mga customer nimo
        // makita ra gihapon ni sa google colab. ubos sa naka butang nga VIEW METHOD
        String votersQuery = "SELECT * FROM tbl_users";
        String[] votersHeaders = {"ID", "FirstName", "LastName", "Email", "ContactNumber", "Address"}; 
        String[] votersColumns = {"u_id", "u_firstname", "u_lastname", "u_email", "u_number", "u_address"};
        
        config conf = new config(); //6. lahi og decleration dri. sa ubos ani. config db manto. kini is config conf. dapat lahi ni sila
        conf.viewRecords(votersQuery, votersHeaders, votersColumns);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        config db = new config(); 
        db.connectDB();  // 1. mao ni katong first i copy nimo then i paste sa config nga aron maka connect kasa SQLITE or sa DATABASE

        
        // 2.dri nga part is gi creatan tikag username and password. Naa ni attempts if ang user--
        // daghan og attempts naay counting if maabot nag 3 mo exit ang system.
        String useradmin = "micky";
        int passadmin = 112233;

        boolean logged = false;
        int att = 0;

        System.out.println("WELCOME TO CATERING BOOKING SYSTEM");
        System.out.println("--------PLEASE LOG IN FIRST--------");
        System.out.println("");
        while (att < 3 && !logged) {

            System.out.print("Enter Admin Username: ");
            String admin = sc.next();

            System.out.print("Enter Admin Password: ");
            int pass = sc.nextInt();

            if (useradmin.equals(admin) && passadmin == pass) {
                System.out.println("LOG IN SUCCESS");
                logged = true;

            } else {
                att++;
                int remain = 3 - att;

                if (remain > 0) {
                    System.out.println("INVALID USERNAME OR PASSWORD. ATTEMPTS LEFT: " + remain);

                } else {
                    System.out.println("TOO MANY ATTEMPTS EXITING SYSTEM");
                    return;

                }

            }
        }
        
        int con;
         do {
            System.out.println("WELCOME TO CATERING BOOKIGN SYSTEM");
            System.out.println("------------------------------------------------");
            System.out.println("1. ADD COSTUMER");
            System.out.println("2. VIEW CUSTOMER");
            System.out.println("3. UPDATE CUSTOMER");
            System.out.println("4. DELETE CUSTOMER");
            System.out.println("5. EXIT");
            System.out.println("------------------------------------------------");
            System.out.print("ENTER YOUR CHOICE FROM (1-4): ");
            int choice = sc.nextInt();

            switch (choice) {
               
            case 1:
                    //3. if mahibong ka walay ENTER ID gi auto increment ra nako which means--
                   // mo hatag ra siya og ID. Makita ra nimo sa SQLITEstudio or sa DATABASE 
                
                    System.out.print("ENTER FIRST NAME: ");
                    String first = sc.next();
                    System.out.print("ENTER LAST NAME: ");
                    String last = sc.next();
                    System.out.print("ENTER EMAIL: ");
                    String email = sc.next();
                    System.out.print("ENTER CONTACT NUMBER: ");
                   int contact = sc.nextInt();
                    System.out.print("ENTER ADDRESS: ");
                    String address = sc.next();

                    String sql = "INSERT INTO tbl_users(u_firstname, u_lastname, u_email, u_number, u_address)VALUES(?,?,?,?,?)";

                    db.addRecord(sql, first, last, email, contact, address); //4. mao ni katong ika duha nga i copy nimo then i paste sa config.
                    break;

                case 2:

                    viewCitizens();

                    break;
                case 3:
                    viewCitizens();
                    
                    System.out.print("ENTER ID to UPDATE: ");
                    int id = sc.nextInt();
                    System.out.print("ENTER NEW FIRST NAME: ");
                    first = sc.next();
                    System.out.print("ENTER NEW LAST NAME: ");
                     last = sc.next();
                    System.out.print("ENTER NEW EMAIL: ");
                     email = sc.next();
                    System.out.print("ENTER NEW CONTACT NUMBER: ");
                   contact = sc.nextInt();
                    System.out.print("ENTER NEW ADDRESS: ");
                     address = sc.next();

                    String qry = "UPDATE tbl_users SET u_firstname = ?, u_lastname = ?, u_email = ?, u_number = ?, u_address = ? WHERE u_id = ?";

                    db.updateRecord(qry, first, last, email, contact, address, id); //7. mao ni ika tulo i copy then paste nimo sa config
                    break;
                case 4:

                    viewCitizens();
                    System.out.print("Enter ID to DELETE:");
                    id = sc.nextInt();
                    qry = "DELETE FROM tbl_users WHERE u_id = ?";
                    db.deleteRecord(qry, id); //8. mao ni  upat na i copy then paste nimo sa config
            }

            System.out.print("\nDo you want to continue (1 = Yes / 0 = No): ");
            con = sc.nextInt();

        } while (con == 1);

        System.out.println("Thank you for using the system!");
        sc.close();
    }

}
