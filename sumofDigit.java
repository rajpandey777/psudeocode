/*
 This program calculates the sum of the digits of a given integer.
Pseudocode:
DECLEARE NUMBER:INTEGER
READ NUMBER
SUM = 0
WHILE NUMBER != 0 DO
    DIGIT = NUMBER % 10
    SUM = SUM + DIGIT
    NUMBER = NUMBER / 10
END WHILE
PRINT SUM

 */
import java.util.Scanner;
public class sumofDigit {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number = scanner.nextInt();
        int sum = 0;
        while (number != 0) {
            sum += number % 10; 
            number /= 10; }
        System.out.println("The sum of the digits is: " + sum);
    }
}
