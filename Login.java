import java.io.*;
import java.util.Scanner;

public class Login {

    private static Scanner sc = new Scanner(System.in);
    private static final String FILE_NAME = "users.txt";

    public static String loginUser() {

        while (true) {

            System.out.println("\n===== LOGIN MENU =====");
            System.out.println("1. Login as HR");
            System.out.println("2. Login as EMPLOYEE");
            System.out.println("3. Register New User");
            System.out.println("4. Exit");
            System.out.print("Enter Choice : ");

            //  Input validation for number
            if (!sc.hasNextInt()) {
                System.out.println("Invalid input! Please enter a number.");
                sc.nextLine(); // clear wrong input
                continue;
            }

            int choice = sc.nextInt();
            sc.nextLine();

            String role = null;

            switch (choice) {
                case 1:
                    role = "HR";
                    break;

                case 2:
                    role = "EMPLOYEE";
                    break;

                case 3:
                    registerUser();
                    continue;

                case 4:
                    System.out.println("Exiting system... Goodbye!");
                    return null;

                default:
                    System.out.println("Invalid Choice! Try Again.\n");
                    continue;
            }

            System.out.print("Enter Username: ");
            String username = sc.nextLine().trim();

            System.out.print("Enter Password: ");
            String password = sc.nextLine().trim();

            if (validateUser(role, username, password)) {
                System.out.println("Login Successful as " + role);
                return role;
            } else {
                System.out.println("Invalid Login! Try Again.\n");
            }
        }
    }

    // ================= REGISTER USER =================
    public static void registerUser() {

        while (true) {

            System.out.print("Register as (HR / EMPLOYEE): ");
            String role = sc.nextLine().toUpperCase().trim();

            if (!role.equals("HR") && !role.equals("EMPLOYEE")) {
                System.out.println("Invalid Role! Please enter HR or EMPLOYEE.");
                continue;
            }

            System.out.print("Enter New Username: ");
            String username = sc.nextLine().trim();

            if (username.isEmpty()) {
                System.out.println("Username cannot be empty!");
                continue;
            }

            if (isUserExists(username)) {
                System.out.println("Username already exists!");
                continue;
            }

            System.out.print("Enter New Password: ");
            String password = sc.nextLine().trim();

            if (password.isEmpty()) {
                System.out.println("Password cannot be empty!");
                continue;
            }

            try {
                FileWriter fw = new FileWriter(FILE_NAME, true);
                fw.write(role + "," + username + "," + password + "\n");
                fw.close();

                System.out.println("User Registered Successfully!");
                break;

            } catch (IOException e) {
                System.out.println("Error saving user!");
                break;
            }
        }
    }

    // ================= VALIDATE LOGIN =================
    public static boolean validateUser(String role, String username, String password) {

        try {
            File file = new File(FILE_NAME);

            if (!file.exists()) {
                return false;
            }

            Scanner fileScanner = new Scanner(file);

            while (fileScanner.hasNextLine()) {
                String line = fileScanner.nextLine();
                String[] data = line.split(",");

                if (data.length == 3) {
                    if (data[0].equals(role) &&
                        data[1].equals(username) &&
                        data[2].equals(password)) {

                        fileScanner.close();
                        return true;
                    }
                }
            }

            fileScanner.close();

        } catch (Exception e) {
            System.out.println("Error reading file!");
        }

        return false;
    }

    // ================= CHECK DUPLICATE USER =================
    public static boolean isUserExists(String username) {

        try {
            File file = new File(FILE_NAME);

            if (!file.exists()) {
                return false;
            }

            Scanner fileScanner = new Scanner(file);

            while (fileScanner.hasNextLine()) {
                String line = fileScanner.nextLine();
                String[] data = line.split(",");

                if (data.length == 3) {
                    if (data[1].equals(username)) {
                        fileScanner.close();
                        return true;
                    }
                }
            }

            fileScanner.close();

        } catch (Exception e) {
            System.out.println("Error checking user!");
        }

        return false;
    }
}
