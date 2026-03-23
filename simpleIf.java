/* This program demonstrates a simple if statement in Java.
Pseudocode:
DECLEARE NUMBER:INTEGER
READ NUMBER
IF NUMBER > 0 THEN
    PRINT NUMBER " is a positive number."
END IF
*/
import java.util.Scanner;
public class simpleIf {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number = scanner.nextInt();
        if (number > 0) {
            System.out.println(number + " is a positive number.");
        }
    }
}
