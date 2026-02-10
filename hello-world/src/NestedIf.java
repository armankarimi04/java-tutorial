import java.util.Scanner;

public class NestedIf {
    public static void main(String[] args) {
        int age = 17;
        if (age >= 18) {
            System.out.println("You are eligible to vote.");
        } else {
            if (age >= 16) {
                System.out.println("You cannot vote, but you can pre-register.");
            } else {
                System.out.println("You are too young to vote.");
            }
        }

        
        // sometimes we can use logical operators instead of nested if statements
        // sometimes this is recommended
        int age1 = 15;
        boolean hasId = true;
        if (age1 >= 18 && hasId) {
            System.out.println("You can enter");
        }

        // sometimes nested if statements can be replaced with else if statements

        // example of when using nested if statements is useful
        Scanner scanner = new Scanner(System.in);

        String correctUsername = "admin";
        String correctPassword = "1234";

        System.out.println("Enter username: ");

        String username = scanner.nextLine();

        // == 
        if (username.equals(correctUsername)) {
            System.out.println("Enter password: ");
            String password = scanner.nextLine();
            
            if (password.equals(correctPassword)) {
                System.out.println("Login ok.");
            } else {
                System.out.println("Incorrect password.");
            }
        } else {
            System.out.println("Incorrect username.");
        }
        
        scanner.close();
    }
}
