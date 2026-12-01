import java.util.Scanner;

public class MainMenu {

    Scanner input;
    int highScore = 0;

    public MainMenu(Scanner input) {
        this.input = input;
    }

    public void showMenu() {

        while (true) {

            System.out.println("\n==============================");
            System.out.println("       CAR RACING GAME");
            System.out.println("==============================");

            System.out.println("1. Start Game");
            System.out.println("2. Instructions");
            System.out.println("3. High Score");
            System.out.println("4. Logout");
            System.out.println("5. Exit");

            System.out.print("\nEnter your choice: ");

            String choice = input.nextLine();

            switch (choice) {

                case "1":

                    Game game = new Game(input);
                    int result = game.startGame();

                    if (result > highScore) {
                        highScore = result;
                    }

                    break;

                case "2":
                    showInstructions();
                    break;

                case "3":
                    System.out.println(
                        "\nHigh Score: " + highScore
                    );
                    break;

                case "4":
                    System.out.println("Logged Out!");
                    return;

                case "5":
                    System.out.println("Thank you for playing!");
                    System.exit(0);
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }

    public void showInstructions() {

        System.out.println("\n====== INSTRUCTIONS ======");
        System.out.println("A = Move Left");
        System.out.println("D = Move Right");
        System.out.println("S = Stay");
        System.out.println("Q = Quit Game");
        System.out.println("Avoid enemy cars!");
        System.out.println("==========================");
    }
}