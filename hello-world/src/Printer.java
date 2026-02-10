public class Printer {
    public static void main(String[] args) {
        System.out.println("hi"); // this is part of java lang

        System.out.println("new line"); // println moves the cursor to a new line (at the end of the entrered text)

        System.out.print("same line"); // print keeps the cursor on the same line

        int number = 42;
        System.out.println("number: " + number); // using concatenation to display string and integer

        double price = 19.99;
        int quantity = 3;
        System.out.printf("Total price for %d items is $%.2f%n", quantity, price * quantity);
        // use printf for formatting
        // %d placeholder for integers
        // %.2f placeholder for a decimal with 2 decimal places
        // %n platform independent way to add a new line

        

    }
}