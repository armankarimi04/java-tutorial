import java.util.Scanner;

public class LargestNumber {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] numbers = new int[4];
        
        for (int i = 0; i < numbers.length; i++) {
            System.out.println("Enter value for index: " + i);
            numbers[i] = scanner.nextInt();
        }

        scanner.close();

        // first, we assume the first number is the largest
        int max = numbers[0];
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] > max) {
                max = numbers[i];
            }
        }

        System.out.println("Max number: " + max);
    }
}
