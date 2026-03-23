/* This program demonstrates the left shift operator in Java.
Pseudocode:
DECLEARE NUM:INTEGER
READ NUM
DECLEARE RESULT:INTEGER
RESULT = NUM << 2
PRINT RESULT
*/
import java.util.Scanner;
public class leftShift {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = scanner.nextInt();
        int result = num << 2; // Left shift by 2 positions
        System.out.println("The result of left shifting " + num + " by 2 positions is: " + result);
    }
}
