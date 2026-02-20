import java.io.*;
import java.util.Scanner;

public class SignupLoginSystem {
    // Function to handle the signup process

    private static final String USER_FILE_PATH = "users.dat";

    public static User signUp(Scanner scanner) throws IOException {
        System.out.println("Enter Your Username: ");
        String username = scanner.nextLine();
        System.out.println("Enter Your Password: ");
        String password = scanner.nextLine();

        User newUser = new User(username, password);
        writeUserToFile(newUser);

        return newUser;
    }

    public static User logIn(Scanner scanner) throws IOException, ClassNotFoundException {
        System.out.println("Enter Your Username: ");
        String LoginUsername = scanner.nextLine();
        System.out.println("Enter Your Password");
        String LoginPassword = scanner.nextLine();

        User retrievingUser = readUserFromFile();

        if (retrievingUser != null && retrievingUser.getUsername().equals(LoginUsername) && retrievingUser.getPassword().equals(LoginPassword)) {

            return retrievingUser;
        } else {
            return null;
        }
    }


    public static void writeUserToFile(User user) throws IOException {
        ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(USER_FILE_PATH));
        oos.writeObject(user);
        oos.close();
    }


    private static User readUserFromFile() {
        try {
            ObjectInputStream ois = new ObjectInputStream(new FileInputStream(USER_FILE_PATH));
            User user = (User) ois.readObject();
            ois.close();
            return user;
        } catch (IOException | ClassNotFoundException e) {
            return null;
        }
    }
    public  void Menu1() {
        System.out.print("\u001B[40m");
        System.out.println("\t\t\t\tChoose An Option..!");
        System.out.print("\u001B[36m");
        System.out.println("----------------------------------------");
        System.out.println("|  Enter 1 for Admin                   |");
        System.out.println("|  Enter 2 for Customer                |");
        System.out.println("----------------------------------------");
        System.out.print("\u001B[0m");


    }
}

