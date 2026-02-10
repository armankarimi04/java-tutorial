public class Operators {
    public static void main(String[] args) {
        // Logical Operators, Comparison Operators, Relational Operators
        // Comparison and Relational are the same

        System.out.println(5 > 3);
        System.out.println(3 < 4);
        System.out.println(5 >= 6);
        System.out.println(6 <= 4);
        System.out.println(6 != 2);
        System.out.println(2 == 2);

        int a = 3;
        int b = 5;

        System.out.println("a < b: " + (a < b));

        // && and
        // || or
        // ! not

        System.out.println(
            (5 < 3) || (6 > 3)
        );

        boolean isValid = true;
        isValid = !isValid; // flip it using the negate operator

        int age = 25;
        boolean hasLicense = true;
        if (age > 18 && hasLicense) {
            System.out.println("You can drive");
        }

        if (age < 18 || !hasLicense) {
            // if hasLicense is false
            System.out.println("You cannot drive");
        }


    }
}
