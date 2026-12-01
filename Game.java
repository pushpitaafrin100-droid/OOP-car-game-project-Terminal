import java.util.Scanner;

public class Game {

    Scanner input;

    PlayerCar player;
    EnemyCar enemy;
    Score score;

    boolean gameOver = false;

    public Game(Scanner input) {

        this.input = input;

        player = new PlayerCar();
        enemy = new EnemyCar();
        score = new Score();
    }

    public int startGame() {

        gameOver = false;

        System.out.println("\nGame Started!");

        while (!gameOver) {

            displayRoad();

            System.out.println("\nScore: " + score.getScore());
            System.out.println("Level: " + score.getLevel());

            System.out.println("\nA = Left");
            System.out.println("D = Right");
            System.out.println("S = Stay");
            System.out.println("B = Back to Main Menu");
            System.out.println("Q = Quit Game");

            System.out.print("\nYour move: ");

            String move = input.nextLine().trim().toUpperCase();

            switch (move) {

                case "A":
                    player.moveLeft();
                    break;

                case "D":
                    player.moveRight();
                    break;

                case "S":
                    player.stay();
                    break;

                case "B":
                    System.out.println("\nReturning to Main Menu...");
                    return score.getScore();

                case "Q":
                    System.out.println("\nExiting Game...");
                    System.exit(0);
                    break;

                default:
                    System.out.println("Invalid move! Try again.");
                    continue;
            }

            enemy.move();

            // Collision Detection

            if (enemy.getPosition() >= 4) {

                if (Collision.check(player, enemy)) {

                    gameOver = true;

                    break;

                } else {

                    score.increase();
                    enemy.reset();
                }
            }
        }

        displayRoad();

        System.out.println("\n==========================");
        System.out.println("       GAME OVER!");
        System.out.println("==========================");

        System.out.println("Your Score: " + score.getScore());
        System.out.println("Your Level: " + score.getLevel());

        System.out.println("\nB = Back to Main Menu");

        System.out.println("==========================");

        System.out.print("Press Enter to continue...");

        input.nextLine();

        return score.getScore();
    }

    public void displayRoad() {

        System.out.println("\n");

        System.out.println("+-------+-------+-------+");

        for (int row = 0; row <= 4; row++) {

            System.out.print("|");

            for (int lane = 0; lane < 3; lane++) {

                String car = "       ";

                if (enemy.getPosition() == row &&
                    enemy.getLane() == lane) {

                    car = "   E   ";
                }

                if (row == 4 &&
                    player.getLane() == lane) {

                    car = "   P   ";
                }

                System.out.print(car + "|");
            }

            System.out.println();
        }

        System.out.println("+-------+-------+-------+");

        System.out.println("P = Player Car");
        System.out.println("E = Enemy Car");
    }
}