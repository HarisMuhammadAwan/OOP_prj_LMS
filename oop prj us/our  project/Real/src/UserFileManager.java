import java.io.*;
import java.util.ArrayList;


public class UserFileManager {
    private static final String USER_FILE_PATH = "users.dat";
    public static ArrayList<User> userList = new ArrayList<User>();

    public static void writeUserToFile(User user) {
        try {
            userList = readUsersFromFile();
            userList.add(user);
            ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(USER_FILE_PATH));
            oos.writeObject(userList);
            //data can redundant ,will check later
            oos.close();
            userList.clear();
        } catch (IOException e) {
            e.getMessage();

        }
    }


    public static ArrayList<User> readUsersFromFile() {


        try {
            File file = new File(USER_FILE_PATH);
            if (file.exists()) {
                ObjectInputStream ois = new ObjectInputStream(new FileInputStream(USER_FILE_PATH));
                userList = (ArrayList<User>) ois.readObject();
                ois.close();
            }
        } catch (IOException | ClassNotFoundException e) {
            e.getMessage();

        }
        return userList;
    }


    public static boolean isUsernameTaken(String userName) {
        userList = readUsersFromFile();
        for (User user : userList) {
            if (user.getUsername().equals(userName)) {
                return true;
            }

        }
        userList.clear();
        return false;

    }


    public static boolean validUser(String userName, String passWord) {
        userList = readUsersFromFile();
        for (User user : userList) {
            if (user.getUsername().equals(userName) && user.getPassword().equals(passWord)) {
                return true;
            }

        }
        userList.clear();
        return false;
    }

}
