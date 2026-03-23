/*
 This program finds the minimum value in an array.
pseudocode:
DECLEARE SIZE:INTEGER
READ SIZE
DECLEARE ARRAY:ARRAY OF INTEGER
FOR I = 0 TO SIZE - 1 DO
    READ ARRAY[I]
END FOR
DECLEARE MIN:INTEGER
SET MIN TO ARRAY[0]
FOR I = 1 TO SIZE - 1 DO
    IF ARRAY[I] < MIN THEN
        SET MIN TO ARRAY[I]
    END IF
END FOR
PRINT "The minimum value in the array is: " + MIN


 */
import java.util.Scanner;
public class minvalueiArray {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the size of the array: ");
        int size = scanner.nextInt();
        int[] array = new int[size];
        System.out.println("Enter " + size + " integers:");
        for (int i = 0; i < size; i++) {
            array[i] = scanner.nextInt();
        }
        int minValue = findMinValue(array);
        System.out.println("The minimum value in the array is: " + minValue);
    }

    public static int findMinValue(int[] arr) {
        int min = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < min) {
                min = arr[i];
            }
        }
        return min;
    }
}
