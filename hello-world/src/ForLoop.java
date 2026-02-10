public class ForLoop {
    public static void main(String[] args) {
        for (int i = 0; i < 5; i++) {
            System.out.println(i);
            // nested for loop
            for (int j = 1; j <= 3; j++) {
                System.out.println(j);
            }
        }
        
        // shortcut for for loop
        // fori

        int i = 1;
        while (i <= 5) {
            System.out.print(i);
            i++;
        }
    }
}