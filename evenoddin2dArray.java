/*
 This program identifies even and odd numbers in a 2D array.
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
PRINT "Even numbers in the array:"
FOR I = 0 TO ROWS - 1 DO
    FOR J = 0 TO COLS - 1 DO
        IF ARRAY[I][J] MOD 2 = 0 THEN
            PRINT ARRAY[I][J] + " "
        END IF
    END FOR
END FOR
PRINT "Odd numbers in the array:"
FOR I = 0 TO ROWS - 1 DO
    FOR J = 0 TO COLS - 1 DO
        IF ARRAY[I][J] MOD 2 != 0 THEN
            PRINT ARRAY[I][J] + " "
        END IF
    END FOR
END FOR
 */
import java.util.Scanner;
public class evenoddin2dArray {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the number of rows: ");
        int rows = scanner.nextInt();
        System.out.print("Enter the number of columns: ");
        int cols = scanner.nextInt();
        
        int[][] array = new int[rows][cols];
        
        System.out.println("Enter the elements of the array:");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                array[i][j] = scanner.nextInt();
            }
        }
        
        System.out.println("Even numbers in the array:");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (array[i][j] % 2 == 0) {
                    System.out.print(array[i][j] + " ");
                }
            }
        }
        
        System.out.println("\nOdd numbers in the array:");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (array[i][j] % 2 != 0) {
                    System.out.print(array[i][j] + " ");
                }
            }
        }

    }
}
