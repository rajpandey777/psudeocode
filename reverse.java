/* This program reverses a given number
pseudocode:
DECLEARE NUMBER:INTEGER
READ NUMBER
REVERSED = 0
WHILE NUMBER != 0 DO
    DIGIT = NUMBER % 10
    REVERSED = REVERSED * 10 + DIGIT
    NUMBER = NUMBER / 10
END WHILE
PRINT REVERSED

 */
import java.util.Scanner;
public class reverse {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number = scanner.nextInt();
        int reversed = 0;
        while (number != 0) {
            int digit = number % 10;
            reversed = reversed * 10 + digit;
            number /= 10;
        }
        System.out.println("Reversed number: " + reversed);
    }
}
