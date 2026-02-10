public class MethodParams {
    public static void main(String[] args) {
        greet("John");

        String name = "Dude";
        greet(name);

        int result = add(4, 9);
        System.out.println(result);
    }

    public static void greet(String name) {
        System.out.println("Hello " + name);
    }

    public static int add(int a, int b) {
        return a + b;
    }
}
