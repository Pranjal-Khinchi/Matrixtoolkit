import java.util.Scanner;

public class MatrixToolkit {

    // Function to input matrix
    public static int[][] inputMatrix(int rows, int cols, Scanner sc) {
        int[][] matrix = new int[rows][cols];
        System.out.println("Enter matrix elements:");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                matrix[i][j] = sc.nextInt();
            }
        }
        return matrix;
    }

    // Function to display matrix
    public static void displayMatrix(int[][] matrix) {
        for (int[] row : matrix) {
            for (int val : row) {
                System.out.print(val + " ");
            }
            System.out.println();
        }
    }

    // Matrix Addition
    public static int[][] addMatrix(int[][] A, int[][] B) {
        int rows = A.length;
        int cols = A[0].length;
        int[][] result = new int[rows][cols];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                result[i][j] = A[i][j] + B[i][j];
            }
        }
        return result;
    }

    // Matrix Multiplication
    public static int[][] multiplyMatrix(int[][] A, int[][] B) {
        int r1 = A.length, c1 = A[0].length;
        int r2 = B.length, c2 = B[0].length;

        int[][] result = new int[r1][c2];

        for (int i = 0; i < r1; i++) {
            for (int j = 0; j < c2; j++) {
                for (int k = 0; k < c1; k++) {
                    result[i][j] += A[i][k] * B[k][j];
                }
            }
        }
        return result;
    }

    // Transpose
    public static int[][] transposeMatrix(int[][] matrix) {
        int rows = matrix.length;
        int cols = matrix[0].length;

        int[][] transpose = new int[cols][rows];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                transpose[j][i] = matrix[i][j];
            }
        }
        return transpose;
    }

    // Determinant (2x2)
    public static int determinant2x2(int[][] matrix) {
        return matrix[0][0]*matrix[1][1] - matrix[0][1]*matrix[1][0];
    }

    // Determinant (3x3)
    public static int determinant3x3(int[][] m) {
        int det = m[0][0]*(m[1][1]*m[2][2] - m[1][2]*m[2][1])
                - m[0][1]*(m[1][0]*m[2][2] - m[1][2]*m[2][0])
                + m[0][2]*(m[1][0]*m[2][1] - m[1][1]*m[2][0]);
        return det;
    }

    // Check Symmetric
    public static boolean isSymmetric(int[][] matrix) {
        int n = matrix.length;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (matrix[i][j] != matrix[j][i]) {
                    return false;
                }
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Matrix Operations Toolkit");
        System.out.println("1. Addition");
        System.out.println("2. Multiplication");
        System.out.println("3. Transpose");
        System.out.println("4. Determinant");
        System.out.println("5. Symmetric Check");

        System.out.print("Choose option: ");
        int choice = sc.nextInt();

        switch (choice) {

            case 1:
                int[][] A = inputMatrix(2, 2, sc);
                int[][] B = inputMatrix(2, 2, sc);
                int[][] sum = addMatrix(A, B);
                System.out.println("Result:");
                displayMatrix(sum);
                break;

            case 2:
                int[][] M1 = inputMatrix(2, 2, sc);
                int[][] M2 = inputMatrix(2, 2, sc);
                int[][] product = multiplyMatrix(M1, M2);
                System.out.println("Result:");
                displayMatrix(product);
                break;

            case 3:
                int[][] T = inputMatrix(2, 2, sc);
                int[][] transpose = transposeMatrix(T);
                System.out.println("Transpose:");
                displayMatrix(transpose);
                break;

            case 4:
                System.out.print("Enter size (2 or 3): ");
                int size = sc.nextInt();
                int[][] D = inputMatrix(size, size, sc);

                if (size == 2) {
                    System.out.println("Determinant: " + determinant2x2(D));
                } else if (size == 3) {
                    System.out.println("Determinant: " + determinant3x3(D));
                } else {
                    System.out.println("Invalid size!");
                }
                break;

            case 5:
                int[][] S = inputMatrix(3, 3, sc);
                if (isSymmetric(S)) {
                    System.out.println("Matrix is Symmetric");
                } else {
                    System.out.println("Matrix is NOT Symmetric");
                }
                break;

            default:
                System.out.println("Invalid choice!");
        }

        sc.close();
    }
}