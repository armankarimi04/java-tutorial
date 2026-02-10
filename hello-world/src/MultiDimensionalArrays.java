public class MultiDimensionalArrays {
    public static void main(String[] args) {
        // array of arrays
        // most common type is a two dimensional array

        int[][] numbers = new int[3][3]; // 3x3 array (2d)

        numbers[0][0] = 10; // first row, first column
        numbers[2][1] = 40; // row 3, column 2

        // initializing directly
        int[][] matrix = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };

        // System.out.println(matrix[1][1]); // 5

        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println(); // new line
        }
    }
}
