import java.util.Scanner;

public class Switch {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter a number for day of the week.");
        int day = scanner.nextInt();
        
        switch (day) {
            case 1:
                System.out.println("Monday");
                break;
            case 2:
                System.out.println("Tuesday");
                break;
            // the rest is omitted for brevity...
            default:
                System.out.println("Neither");
                break;
        }

        scanner.close();

        // use swtich when needed to compare single values, exact matches, improves readability
        // use if for complex conditions and when need to use logical comparisons

    }
}
