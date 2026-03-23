/*
 This program finds the maximum value in an array.
pseudocode:
DECLEARE SIZE:INTEGER
READ SIZE
DECLEARE ARRAY:ARRAY OF INTEGER
FOR I = 0 TO SIZE - 1 DO
    READ ARRAY[I]
END FOR
DECLEARE MAX:INTEGER
SET MAX TO ARRAY[0]
FOR I = 1 TO SIZE - 1 DO
    IF ARRAY[I] > MAX THEN
        SET MAX TO ARRAY[I]
    END IF
END FOR
PRINT "The maximum value in the array is: " + MAX

 */
import java.util.Scanner;
public class maxvalueinArray {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the size of the array: ");
        int size = scanner.nextInt();
        int[] array = new int[size];
        System.out.println("Enter " + size + " integers:");
        for (int i = 0; i < size; i++) {
            array[i] = scanner.nextInt();
        }
        int maxValue = findMaxValue(array);
        System.out.println("The maximum value in the array is: " + maxValue);
    }

    public static int findMaxValue(int[] arr) {
        int max = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }
        return max;
    }

}
