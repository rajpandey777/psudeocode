/* This program checks if a specific digit is present in a given number
pseudocode:
DECLEARE NUMBER:INTEGER
READ NUMBER
DECLEARE DIGIT:INTEGER
READ DIGIT
IS_PRESENT = FALSE
TEMP = NUMBER
WHILE TEMP > 0 DO
    LAST_DIGIT = TEMP % 10
    IF LAST_DIGIT = DIGIT THEN
        IS_PRESENT = TRUE
        BREAK
    END IF
    TEMP = TEMP / 10
END WHILE
IF IS_PRESENT THEN
    PRINT "The digit " DIGIT " is present in the number " NUMBER "."
ELSE
    PRINT "The digit " DIGIT " is not present in the number " NUMBER "."
END IF

 */
import java.util.Scanner;
public class DigitIsPresent {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number = scanner.nextInt();
        System.out.print("Enter a digit to check: ");
        int digit = scanner.nextInt();
        
        boolean isPresent = false;
        int temp = number;
        
        while (temp > 0) {
            int lastDigit = temp % 10;
            if (lastDigit == digit) {
                isPresent = true;
                break;
            }
            temp /= 10;
        }
        
        if (isPresent) {
            System.out.println("The digit " + digit + " is present in the number " + number + ".");
        } else {
            System.out.println("The digit " + digit + " is not present in the number " + number + ".");
        }
    }
}
