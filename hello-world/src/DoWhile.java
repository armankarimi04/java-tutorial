import java.util.Scanner;

public class DoWhile {
    public static void main(String[] args) {
        // do while - will run at least once

        Scanner scanner = new Scanner(System.in);

        int number;
        do {
            System.out.println("Enter a positive number:");
            number = scanner.nextInt();
        } while (number <= 0);

        System.out.println("You entered: " + number);
        scanner.close();

        // while checks the condition before execution
        // do while runs at least once before checking the condition
    }
}
