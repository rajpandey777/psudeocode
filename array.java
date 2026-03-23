/*
 This program creates an array of integers and displays its elements.
Pseudocode:
DECLEARE SIZE:INTEGER
READ SIZE
DECLEARE NUMBERS:ARRAY OF INTEGER
FOR I = 0 TO SIZE - 1 DO
    READ NUMBERS[I]
END FOR
PRINT "The elements of the array are:"
FOR I = 0 TO SIZE - 1 DO
    PRINT NUMBERS[I]
END FOR
 */
import java.util.Scanner;
public class array {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the size of the array: ");
        int size = scanner.nextInt();
        int[] numbers = new int[size];
        System.out.println("Enter the elements of the array:");
        for (int i = 0; i < size; i++) {
            numbers[i] = scanner.nextInt();
        }
        System.out.println("The elements of the array are:");
        for (int i = 0; i < numbers.length; i++) {
            System.out.println(numbers[i]);
        }
    }
}
