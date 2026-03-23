/* This program calculates the factorial of a given number 
pseudocode:
DECLEARE NUMBER:INTEGER
READ NUMBER
FACTORIAL = 1
FOR I = 1 TO NUMBER DO
    FACTORIAL = FACTORIAL * I
END FOR
*/
import java.util.Scanner;
public class factorial {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number = scanner.nextInt();
        int factorial = 1;
        for (int i = 1; i <= number; i++) {
            factorial *= i;
        }
        System.out.println("The factorial of " + number + " is: " + factorial);
    }
}
