/*
 This program checks if a given integer is a palindrome.
Pseudocode:
DECLEARE NUMBER:INTEGER
READ NUMBER
SET ORIGINAL_NUMBER = NUMBER
SET REVERSED_NUMBER = 0
WHILE NUMBER != 0 DO
    DIGIT = NUMBER % 10
    REVERSED_NUMBER = REVERSED_NUMBER * 10 + DIGIT
    NUMBER = NUMBER / 10
END WHILE
IF ORIGINAL_NUMBER = REVERSED_NUMBER THEN
    PRINT ORIGINAL_NUMBER " is a palindrome."
ELSE
    PRINT ORIGINAL_NUMBER " is not a palindrome."
END IF

 */
import java.util.Scanner;
public class palindrome {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a integer: ");
        int number = scanner.nextInt();
        int originalNumber = number;
        int reversedNumber = 0;
        while (number != 0) {
            int digit = number % 10;
            reversedNumber = reversedNumber * 10 + digit;
            number /= 10;
        }   
        if (originalNumber == reversedNumber) {
            System.out.println(originalNumber + " is a palindrome.");
        } else {
            System.out.println(originalNumber + " is not a palindrome.");
        }
    }
}
