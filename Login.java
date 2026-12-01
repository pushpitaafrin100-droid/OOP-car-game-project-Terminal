import java.util.HashMap;
import java.util.Scanner;

public class Login {

    private HashMap<String, String> users;
    private Scanner input;

    public Login(Scanner input) {
        this.input = input;
        users = new HashMap<>();
    }

    public boolean register() {

        System.out.println("\n===== USER REGISTRATION =====");

        System.out.print("Enter Username: ");
        String username = input.nextLine().trim();

        if (username.isEmpty()) {
            System.out.println("Username cannot be empty!");
            return false;
        }

        if (users.containsKey(username)) {
            System.out.println("Username already exists!");
            return false;
        }

        System.out.print("Enter Password: ");
        String password = input.nextLine();

        if (password.length() < 4) {
            System.out.println("Password must be at least 4 characters!");
            return false;
        }

        users.put(username, password);

        System.out.println("Registration Successful!");
        return true;
    }

    public boolean login() {

        System.out.println("\n===== USER LOGIN =====");

        System.out.print("Username: ");
        String username = input.nextLine().trim();

        System.out.print("Password: ");
        String password = input.nextLine();

        if (users.containsKey(username) &&
            users.get(username).equals(password)) {

            System.out.println("\nLogin Successful!");
            System.out.println("Welcome, " + username + "!");

            return true;
        }

        System.out.println("\nInvalid Username or Password!");
        return false;
    }

    public void loginMenu() {

        while (true) {

            System.out.println("\n==============================");
            System.out.println("       CAR GAME ACCOUNT");
            System.out.println("==============================");

            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Continue as Guest");
            System.out.println("4. Exit");

            System.out.print("\nEnter Choice: ");

            String choice = input.nextLine();

            switch (choice) {

                case "1":
                    register();
                    break;

                case "2":
                    if (login()) {
                        System.out.println("Opening Main Menu...");
                        new MainMenu(input).showMenu();
                    }
                    break;

                case "3":
                    System.out.println("\nWelcome Guest!");
                    System.out.println("You are playing as a Guest.");

                    new MainMenu(input).showMenu();
                    break;

                case "4":
                    System.out.println("Goodbye!");
                    return;

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}