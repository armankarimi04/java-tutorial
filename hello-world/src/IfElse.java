import java.util.Scanner;

public class IfElse {
    public static void main(String[] args) {
        int number = 5;
        if (number > 0) {
            // code to run if condition is true
            System.out.println("The number is positive.");
        } else if (number == 0) {
            // alternative check (could be true or false)
            System.out.println("Number is zero.");
        } else {
            // otherwise (no checks were true)
            System.out.println("The number is negative.");
        }

        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter your score: ");
        int score = scanner.nextInt();

        if (score >= 90) {
            System.out.println("Grade A");
            System.out.println("Well done.");
        } else if (score >= 80) {
            System.out.println("Grade B");
        } else if (score >= 70) {
            System.out.println("Grade C");
        }
        else if (score >= 60 && score <= 69) {
            System.out.println("Grade D");
        } else {
            System.out.println("Grade F");
        }

        // if there is only one statement in if clause, the curly braces can be omitted

        scanner.close();
    }
}
