import java.awt.*;
import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;
    public class Main implements Serializable{
        Book book = new Book();


        public static void main(String[] args) throws Exception {
            Order_Customer OC=new Order_Customer();
            Customer_signup CS=new Customer_signup();
            SignupLoginSystem sign = new SignupLoginSystem();
            Scanner sc = new Scanner(System.in);
            System.out.print("\u001B[40m");
            System.out.println("\n\n\t\tWelCome To The E-Book Management System");
            User currentUser = null;
            sign.Menu1();
            int choice1 = sc.nextInt();
            int  password_Admin=0;
            if (choice1 == 1) {
                System.out.println("Enter code for Admin");
                password_Admin = sc.nextInt();
                sc.nextLine();
                while (password_Admin != 123) {
                    System.out.println("Wrong Passcode!!!");
                    System.out.println("********* Try again **********");
                    System.out.println("Enter code for Admin");
                    password_Admin = sc.nextInt();
                    sc.nextLine();
                }
                if (password_Admin == 123) {
                    try {
                        BookManagementSystem bookManagementSystem = new BookManagementSystem(currentUser);
                        bookManagementSystem.run();
                    } catch (Exception e) {
                        e.getMessage();
                    }
                } else {
                    System.out.print("\u001B[31m");
                    System.out.println("\n\t\t\t\t<<<Wrong passcode!!!!>>>\n");
                    System.out.print("\u001B[0m");
                }
            }
                else {
                Menu2();
                int choice2=sc.nextInt();
                switch (choice2){
                    case 1:
                        CS.login();
                        break;
                    case 2:
                        sc.nextLine();
                        CS.signup();

                }
            }
        }
        public static void Menu2() {
            System.out.print("\u001B[40m");
            System.out.println("\t\t\t\tChoose An Option..!");
            System.out.print("\u001B[36m");
            System.out.println("----------------------------------------");
            System.out.println("|  Enter 1 To Login                    |");
            System.out.println("|  Enter 2 To Signup                   |");
            System.out.println("----------------------------------------");
            System.out.print("\u001B[0m");


        }
    }
