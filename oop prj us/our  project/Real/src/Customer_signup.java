import java.util.Scanner;

public class Customer_signup implements UserInterface{
    User currentUser = null;
    Scanner sc = new Scanner(System.in);
    Order_Customer OC=new Order_Customer();

    public void signup() throws Exception {
        String username = null;
        Scanner sc = new Scanner(System.in);
        System.out.println("\t\tEnter a New Username:");
        username = sc.nextLine();
        while ((UserFileManager.isUsernameTaken(username))) {
           // Scanner sc = new Scanner(System.in);
            System.out.print("\u001B[31m");
            System.out.println("\n\t\t\t\t<<<Username Already Taken! Please Try Another Username.>>>\n");
            System.out.print("\u001B[0m");
            System.out.println("\t\tEnter a New Username:");
            username = sc.nextLine();
        }

        if (UserFileManager.isUsernameTaken(username)) {
            System.out.print("\u001B[31m");
            System.out.println("\n\t\t\t\t<<<Username Already Taken! Please Try Another Username.>>>\n");
            System.out.print("\u001B[0m");
        } else {
            System.out.println("\t\tEnter a New Password:");
            String password = sc.nextLine();

            User user = new User(username, password);
            UserFileManager.writeUserToFile(user);
            System.out.print("\u001B[32m");
            System.out.println("\n\t\t\t\t<<<Signup Successful! You Can Login Now.>>>\n");
            login();
            System.out.print("\u001B[0m");
        }
    }

    public void login() throws Exception {
        System.out.print("\u001B[35m");
        System.out.println("\t\tEnter Your Username:");
        String username = sc.nextLine();
        System.out.println("\t\tEnter Your Password:");
        String password = sc.nextLine();
        System.out.print("\u001B[0m");
        if (UserFileManager.validUser(username, password)) {
            currentUser = new User(username, password);
            System.out.print("\u001B[32m");
            System.out.println("\n\t\t\t\t<<<Login Successful!>>>\n");
            System.out.print("\u001B[0m");
            OC.customer_run();
    }
                         else {

            System.out.println("\n\t\t\t\t");
            System.out.print("\u001B[40m");
            System.out.println("<<<Invalid username or password! Please try again.>>>");
            System.out.print("\u001B[0m");


            System.out.println("\n");

        }
        OC.customer_run();

    }
}

