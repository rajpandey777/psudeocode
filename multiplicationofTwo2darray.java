/*
 This program multiplies two 2D arrays.
Pseudocode:
DECLEARE ROWS1:INTEGER
DECLEARE COLS1:INTEGER
DECLEARE ROWS2:INTEGER
DECLEARE COLS2:INTEGER
READ ROWS1
READ COLS1
READ ROWS2
READ COLS2
IF COLS1 != ROWS2 THEN
    PRINT "Error: The number of columns in the first matrix must be equal to the number of rows in the second matrix."
    EXIT
END IF
DECLEARE MATRIX1:2D ARRAY OF INTEGER
DECLEARE MATRIX2:2D ARRAY OF INTEGER
DECLEARE RESULT:2D ARRAY OF INTEGER
FOR I = 0 TO ROWS1 - 1 DO
    FOR J = 0 TO COLS1 - 1 DO
        READ MATRIX1[I][J]
    END FOR
END FOR
FOR I = 0 TO ROWS2 - 1 DO
    FOR J = 0 TO COLS2 - 1 DO
        READ MATRIX2[I][J]
    END FOR
END FOR
FOR I = 0 TO ROWS1 - 1 DO
    FOR J = 0 TO COLS2 - 1 DO
        SET RESULT[I][J] TO 0
        FOR K = 0 TO COLS1 - 1 DO
            RESULT[I][J] = RESULT[I][J] + (MATRIX1[I][K] * MATRIX2[K][J])
        END FOR
    END FOR
END FOR
PRINT "Result of multiplication:"
FOR I = 0 TO ROWS1 - 1 DO
    FOR J = 0 TO COLS2 - 1 DO
        PRINT RESULT[I][J] + " "
    END FOR
    PRINT NEW LINE
END FOR

 */
import java.util.Scanner;
public class multiplicationofTwo2darray {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the number of rows for the first matrix: ");
        int rows1 = scanner.nextInt();
        System.out.print("Enter the number of columns for the first matrix: ");
        int cols1 = scanner.nextInt();
        
        System.out.print("Enter the number of rows for the second matrix: ");
        int rows2 = scanner.nextInt();
        System.out.print("Enter the number of columns for the second matrix: ");
        int cols2 = scanner.nextInt();
        
        if (cols1 != rows2) {
            System.out.println("Error: The number of columns in the first matrix must be equal to the number of rows in the second matrix.");
            return;
        }
        
        int[][] matrix1 = new int[rows1][cols1];
        int[][] matrix2 = new int[rows2][cols2];
        int[][] result = new int[rows1][cols2];
        
        System.out.println("Enter elements of the first matrix:");
        for (int i = 0; i < rows1; i++) {
            for (int j = 0; j < cols1; j++) {
                matrix1[i][j] = scanner.nextInt();
            }
        }
        
        System.out.println("Enter elements of the second matrix:");
        for (int i = 0; i < rows2; i++) {
            for (int j = 0; j < cols2; j++) {
                matrix2[i][j] = scanner.nextInt();
            }
        }
        
        // Multiplying the two matrices
        for (int i = 0; i < rows1; i++) {
            for (int j = 0; j < cols2; j++) {
                result[i][j] = 0;
                for (int k = 0; k < cols1; k++) {
                    result[i][j] += matrix1[i][k] * matrix2[k][j];
                }
            }
        }
        
        // Printing the result
        System.out.println("Result of multiplication:");
        for (int i = 0; i < rows1; i++) {
            for (int j = 0; j < cols2; j++) {
                System.out.print(result[i][j] + " ");
            }
            System.out.println();
        }
    }

}
