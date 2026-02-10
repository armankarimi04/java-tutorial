public class HelloWorld {
    public static void main(String[] args) { // array of string args
        System.out.println("Hello World.");

        // primitive data types
        byte small = 25; // small integers
        short another = 122; // a bit larger than byte
        int big = 14515; // larger
        long huge = 523663L; // huge numbers (notice the uppercase L at the end of the digit)
        
        float avg = 19.9F; // small decimals
        double avg2 = 3.1445436; // precise decimals

        char someChar = 'C'; // a char
        String someString = "Some string";

        boolean isJavaGood = true;

        // each primitive data type has a fixed size in memory (even if value is not enough to take up the entire size)
        // primitive types are stored directly on memory, making them faster than objects

        // declaring and initializing variables
        int count;
        count = 0;

        // letters, $, and _ can be used for naming variables
        // variable names cannot start with numbers

        // use camelCase convention

        int number1 = 10, number2 = 20;
        int sum = number1 + number2;
        System.out.println("Sum: " + sum);

        int score = 50;
        score = 60;

        // type casting and conversion
        // implicit conversion (widening) happens automatically when java converts smaller data type to a larger
        // without data loss
        int myInt = 100;
        double myDouble = myInt; // implicit conversion
        // myInt is now double 100.0

        // explicit conversion, done manually to convert larger to smaller
        // if not done carefully can lead to data loss and unexpected behavior
        double myDouble2 = 9.8; 
        int myInt2 = (int) myDouble2; // explicit casting
        System.out.println(myInt2); // 9

        long myLong = 7296872942573495L;
        int smallInt = (int) myLong;
        System.out.println("->" + smallInt); // the result is an entirely different number
        // RISKY, use with caution

        // type casting from larger to smaller is ok
        int number3 = 10;
        double number4 = 3.5;
        double result = number3 + number4;
        System.out.println(result); // 13.5

        String input = "42"; // suppose this is input from user
        int intValue = Integer.parseInt(input); // we use this method to convert to integer

    }

    // psvm -> shortcut to add public static void main
    // sout -> shortcut for System.out.println();

    // java is case-sensitive
    int age = 10;
    int Age = 12;
    boolean isOk = false;

    // class name and filename must be the same HelloWorld.java = HelloWorld

    int myVariable = 1;

    public static void calculateSum() {
        // notice method name

        if (true) {
            System.out.println("This is true");
        }
    }

}

