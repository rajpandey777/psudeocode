/*
 This program creates a 2D array and fills it with user input.
Pseudocode:
DECLEARE ARRAY:2D ARRAY OF INTEGER  
FOR I = 0 TO 1 DO
    FOR J = 0 TO 1 DO
        READ ARRAY[I][J]
    END FOR
END FOR
PRINT "The 2D array you entered is:"
FOR I = 0 TO 1 DO
    FOR J = 0 TO 1 DO
        PRINT ARRAY[I][J] + " "
    END FOR
    PRINT NEW LINE
END FOR

 */
import java.util.Scanner;
public class twoDarray {
    public static void main(String[] args) {
        int[][] array = new int[2][2];
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter 4 integers to fill the 2D array:");
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                array[i][j] = scanner.nextInt();
            }
        }
        System.out.println("The 2D array you entered is:");
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                System.out.print(array[i][j] + " ");
            }
            System.out.println();
        }
    }
}
