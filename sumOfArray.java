/* This program calculates the sum of elements in an array. 
pseudocode:
DECLEARE SIZE:INTEGER
READ SIZE
DECLEARE NUMBERS:ARRAY OF INTEGER
FOR I = 0 TO SIZE - 1 DO
    READ NUMBERS[I]
END FOR
DECLEARE SUM:INTEGER
SET SUM TO 0
FOR I = 0 TO SIZE - 1 DO
    ADD NUMBERS[I] TO SUM
END FOR
PRINT "The sum of the array elements is: " + SUM

*/
import java.util.Scanner;
public class sumOfArray {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the size of the array: ");
        int size = scanner.nextInt();
        int[] numbers = new int[size];
        System.out.println("Enter the elements of the array:");
        for (int i = 0; i < size; i++) {
            numbers[i] = scanner.nextInt();
        }
        int sum = 0;
        for (int i = 0; i < numbers.length; i++) {
            sum += numbers[i];
        }
        System.out.println("The sum of the array elements is: " + sum);
    }
}