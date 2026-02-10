public class AccessArrays {
    public static void main(String[] args) {
        int[] numbers = {10, 20, 30, 40, 50};
        System.out.println(numbers[0]); // accessing the first element

        for (int i = 0; i < numbers.length; i++) {
            // using the length property which here is 5
            System.out.println(numbers[i]);
        }

        // enhanced for loops
        for (int number: numbers) {
            // iterate through numbers using number
            // number represents each element
            System.out.println("->" + number);
        }
    }
}
