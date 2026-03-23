/* This program checks if a number is even or odd.
Pseudocode:
DECLEARE NUMBER:INTEGER
READ NUMBER
IF NUMBER MOD 2 == 0 THEN
    PRINT NUMBER " is an even number."
ELSE
    PRINT NUMBER " is an odd number."
END IF
*/
import java.util.Scanner;
public class evenOdd {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number = scanner.nextInt();
        if (number % 2 == 0) {
            System.out.println(number + " is an even number.");
        } else {
            System.out.println(number + " is an odd number.");
        }
    }
}
