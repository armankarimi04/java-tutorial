public class ArithmeticOperators {
    public static void main(String[] args) {
        
        int a = 10;
        int b = 20;

        int sum = a + b;
        System.out.println("Sum -> " + sum); // 30

        int difference = a - b;
        System.out.println("Difference -> " + difference); // -10

        int mul = a * b;
        System.out.println(mul); // 200

        int div = a / b;
        System.out.println(div); // 0

        // IMPORTANT
        // for division, it is highly recommended to use double for accurate results
        // operands should be double as well (or at least cast one of them to double)
        double divResult = (double) 5 / 2; // 2.5
        System.out.println(divResult);

        // divide by 0 will result into an error

        int remainder = 10 % 3;
        System.out.println(remainder); // 1

        
    }
}
