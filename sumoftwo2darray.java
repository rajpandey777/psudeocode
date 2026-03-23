/*
 This program calculates the sum of two 2D arrays.
Pseudocode:
DECLEARE ROWS:INTEGER
DECLEARE COLS:INTEGER
READ ROWS
READ COLS
DECLEARE ARRAY1:2D ARRAY OF INTEGER
DECLEARE ARRAY2:2D ARRAY OF INTEGER
DECLEARE SUMARRAY:2D ARRAY OF INTEGER
FOR I = 0 TO ROWS - 1 DO
    FOR J = 0 TO COLS - 1 DO
        READ ARRAY1[I][J]
    END FOR
END FOR
FOR I = 0 TO ROWS - 1 DO
    FOR J = 0 TO COLS - 1 DO
        READ ARRAY2[I][J]
    END FOR
END FOR
FOR I = 0 TO ROWS - 1 DO
    FOR J = 0 TO COLS - 1 DO
        SUMARRAY[I][J] = ARRAY1[I][J] + ARRAY2[I][J]
    END FOR
END FOR
PRINT "The sum of the two arrays is:"
FOR I = 0 TO ROWS - 1 DO
    FOR J = 0 TO COLS - 1 DO
        PRINT SUMARRAY[I][J] + " "
    END FOR
    PRINT ""
END FOR

 */
import java.util.Scanner;
public class sumoftwo2darray {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the number of rows: ");
        int rows = scanner.nextInt();
        System.out.print("Enter the number of columns: ");
        int cols = scanner.nextInt();
        
        int[][] array1 = new int[rows][cols];
        int[][] array2 = new int[rows][cols];
        int[][] sumArray = new int[rows][cols];
        
        System.out.println("Enter the elements of the first array:");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                array1[i][j] = scanner.nextInt();
            }
        }
        
        System.out.println("Enter the elements of the second array:");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                array2[i][j] = scanner.nextInt();
            }
        }
        
        // Calculate the sum of the two arrays
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                sumArray[i][j] = array1[i][j] + array2[i][j];
            }
        }
        
        // Print the resulting sum array
        System.out.println("The sum of the two arrays is:");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                System.out.print(sumArray[i][j] + " ");
            }
            System.out.println();
        }
    }
}
