/* This program checks if a number is positive, negative, or zero.
Pseudocode:
DECLEARE NUMBER:INTEGER
READ NUMBER
IF NUMBER >= 0 THEN
    PRINT NUMBER " is a positive number or zero."
ELSE
    PRINT NUMBER " is a negative number."
END IF

 */
import java.util.Scanner;
public class positivenegative {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number = scanner.nextInt();
        if (number >= 0) {
            System.out.println(number + " is a positive number or zero.");
        } else {
            System.out.println(number + " is a negative number.");
        } 
    }
}
