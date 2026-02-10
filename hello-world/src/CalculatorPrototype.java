import java.util.Scanner;

public class CalculatorPrototype {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter the first number: ");
        double num1 = scanner.nextDouble();

        System.out.println("Enter the second number: ");
        double num2 = scanner.nextDouble();

        double sum = num1 + num2;
        double diff = num1 - num2;
        double product = num1 * num2;
        double fraction = num1 / num2;

        System.out.println("Results:");
        System.out.println(sum);
        System.out.println(diff);
        System.out.println(product);
        System.out.println(fraction);

        scanner.close();
    }
}
