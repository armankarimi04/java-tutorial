import java.util.Random;
import java.util.Scanner;

public class NumberGuesser {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        int secretNumber = random.nextInt(100) + 1; // we add one to make sure zero will not be used
        int guess = 0;
        int attempts = 0;

        System.out.println("Welcome to this game.");
        System.out.println("Guess the number between 1 - 100");

        do {
            System.out.println("Enter your guess");
            guess = scanner.nextInt();
            attempts++;
            if (guess < secretNumber) {
                System.out.println("Too low.");
            } else if (guess > secretNumber) {
                System.out.println("Too high.");
            } else {
                System.out.println("Yay. in " + attempts + " attempts.");
            }
        } while (guess != secretNumber);

        scanner.close();
    }
}
