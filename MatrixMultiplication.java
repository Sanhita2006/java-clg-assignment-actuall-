
import java.util.Scanner;

class Matrix {
    int row, col;
    int a[][];

    void setDimensions(int row, int col) {
        this.row = row;
        this.col = col;
        a = new int[row][col];
    }

    void accept(Scanner sc) {
        System.out.println("Enter matrix elements:");

        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                a[i][j] = sc.nextInt();
            }
        }
    }

    void display() {
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                System.out.print(a[i][j] + "\t");
            }
            System.out.println();
        }
    }

    Matrix multiply(Matrix m) {
        if (col != m.row) {
            System.out.println("Matrix multiplication not possible.");
            return null;
        }

        Matrix result = new Matrix();
        result.setDimensions(row, m.col);

        for (int i = 0; i < row; i++) {
            for (int j = 0; j < m.col; j++) {
                for (int k = 0; k < col; k++) {
                    result.a[i][j] += a[i][k] * m.a[k][j];
                }
            }
        }

        return result;
    }
}

public class MatrixMultiplication {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Matrix m1 = new Matrix();
        Matrix m2 = new Matrix();

        System.out.print("Enter rows and columns of first matrix: ");
        int r1 = sc.nextInt();
        int c1 = sc.nextInt();

        m1.setDimensions(r1, c1);
        m1.accept(sc);

        System.out.print("Enter rows and columns of second matrix: ");
        int r2 = sc.nextInt();
        int c2 = sc.nextInt();

        m2.setDimensions(r2, c2);
        m2.accept(sc);

        System.out.println("First Matrix:");
        m1.display();

        System.out.println("Second Matrix:");
        m2.display();

        Matrix result = m1.multiply(m2);

        if (result != null) {
            System.out.println("Resultant Matrix:");
            result.display();
        }

        sc.close();
    }
}
