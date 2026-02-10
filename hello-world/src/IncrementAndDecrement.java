public class IncrementAndDecrement {
    public static void main(String[] args) {
        // ++
        // --

        int x = 5;
        x++;

        System.out.println(x); // 6

        x--;
        System.out.println(x); // 5

        int b = x++;
        System.out.println(b); // 5
        // b is assigned the value of x first (postincrement)
        // and then the value of x is incremented

        int c = ++x;
        System.out.println(c); // 6
        // this is preincrement

    }
}
