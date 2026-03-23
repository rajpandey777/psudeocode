/*
 This program checks if a given integer is an Armstrong number.
Pseudocode:
DECLEARE NUMBER:INTEGER
READ NUMBER
SET ORIGINAL_NUMBER = NUMBER
SET RESULT = 0
WHILE ORIGINAL_NUMBER != 0 DO
    DIGIT = ORIGINAL_NUMBER % 10
    RESULT = RESULT + (DIGIT ^ 3)
    ORIGINAL_NUMBER = ORIGINAL_NUMBER / 10
END WHILE
IF RESULT = NUMBER THEN
    PRINT NUMBER " is an Armstrong number."
ELSE
    PRINT NUMBER " is not an Armstrong number."
END IF

 */
import java.util.Scanner;
public class armstrong {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number = scanner.nextInt();
        int originalNumber = number;
        int result = 0;
        while (originalNumber != 0) {
            int digit = originalNumber % 10;
            result += Math.pow(digit, 3);
            originalNumber /= 10;
        }
        if (result == number) {
            System.out.println(number + " is an Armstrong number.");
        } else {
            System.out.println(number + " is not an Armstrong number.");
        }
    }
}
