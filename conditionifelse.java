/* This program checks if a number is greater than 5 or not
Pseudocode:
DECLEARE NUMBER:INTEGER
READ NUMBER
IF NUMBER > 5 THEN
    PRINT NUMBER " is greater than or equal to 5."
ELSE
    PRINT NUMBER " is not greater than or equal to 5."
END IF
*/
import java.util.Scanner;
public class conditionifelse {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number = scanner.nextInt();
        if (number >= 5) {
            System.out.println(number + " is greater than or equal to 5.");
        } else {
            System.out.println(number + " is not greater than or equal to 5.");
        }
    }
}
