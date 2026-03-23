/* This program demonstrates the right shift operator in Java.
Pseudocode:
DECLEARE NUM:INTEGER
READ NUM
DECLEARE RESULT:INTEGER
RESULT = NUM >> 2
PRINT RESULT
*/
import java.util.Scanner;
public class rightShift {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = scanner.nextInt();
        int result = num >> 2;
        System.out.println("The result of right shifting " + num + " by 2 positions is: " + result);
    }
}
