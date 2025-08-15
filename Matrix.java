package Day_7;

public class Matrix {

    public static void addMatrices(int[][] matrix1, int[][] matrix2) {
        int[][] result = new int[2][3];

        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 3; j++) {
                result[i][j] = matrix1[i][j] + matrix2[i][j];
            }
        }
        System.out.println("Resultant Matrix after Addition:");
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(result[i][j] + " ");
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        int[][] matrix1 = {
                {1, 4, 3},
                {4, 5, 6}
        };

        int[][] matrix2 = {
                {6, 5, 4},
                {2, 3, 0}
        };

        addMatrices(matrix1, matrix2);
    }
}


