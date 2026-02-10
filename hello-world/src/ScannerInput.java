import java.util.Scanner;

public class ScannerInput {
    public static void main(String[] args) {
        // part of java util package
        // designed to read input from different sources: keyboard, files or streams

        Scanner scanner = new Scanner(System.in);
        // System.in specifies that input will come from the keyboard

        System.out.println("Enter your name:");
        String name = scanner.nextLine();
        
        System.out.println("Hello " + name);

        System.out.println("Enter your age:");
        int age = scanner.nextInt();

        System.out.println("Your age is: " + age);

        System.out.println("Input your salary:");
        double salary = scanner.nextDouble();

        System.out.println(salary);

        String text = scanner.next();
        // reading a single word (even if you input multiple words, only the first will be read)
        System.out.println("text: " + text);
        // you can call next() one more time to store the second word as well

        scanner.close();
    }
}
