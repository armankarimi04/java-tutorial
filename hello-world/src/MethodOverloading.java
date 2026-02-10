public class MethodOverloading {
    public static void main(String[] args) {
        // method overloading happens when different methods have the same name
        // but different params

        System.out.println(multiply(10, 5));
        System.out.println(multiply(2.1, 5.5));
    }

    public static int multiply(int a, int b) {
        return a * b;
    }

    public static double multiply(double a, double b) {
        return a * b;
    }
}
