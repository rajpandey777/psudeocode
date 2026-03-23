/*
 This program calculates the sum of all elements in a 2D array.
Pseudocode:
DECLEARE ROWS:INTEGER
DECLEARE COLS:INTEGER
READ ROWS
READ COLS
DECLEARE ARRAY:2D ARRAY OF INTEGER
FOR I = 0 TO ROWS - 1 DO
    FOR J = 0 TO COLS - 1 DO
        READ ARRAY[I][J]
    END FOR
END FOR
DECLEARE SUM:INTEGER
SET SUM TO 0
FOR I = 0 TO ROWS - 1 DO
    FOR J = 0 TO COLS - 1 DO
        ADD ARRAY[I][J] TO SUM
    END FOR
END FOR
PRINT "The sum of all elements in the 2D array is: " + SUM
 */
import java.util.Scanner;
public class sumof2dArray {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the number of rows: ");
        int rows = scanner.nextInt();
        System.out.print("Enter the number of columns: ");
        int cols = scanner.nextInt();
        
        int[][] array = new int[rows][cols];
        System.out.println("Enter the elements of the 2D array:");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                array[i][j] = scanner.nextInt();
            }
        }
        
        int sum = 0;
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                sum += array[i][j];
            }
        }
        
        System.out.println("The sum of all elements in the 2D array is: " + sum);
    }
}
