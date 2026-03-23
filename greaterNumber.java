/* This program compares two numbers and prints the greater one
Pseudocode:
DECLEARE NUM1, NUM2: INTEGER
READ NUM1, NUM2
IF NUM1 > NUM2 THEN
    PRINT NUM1 " is greater than " NUM2
ELSE IF NUM2 > NUM1 THEN
    PRINT NUM2 " is greater than " NUM1
ELSE
    PRINT "Both numbers are equal."
END IF

 */
import java.util.Scanner;
public class greaterNumber {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the first number: ");
        int num1 = scanner.nextInt();
        System.out.print("Enter the second number: ");
        int num2 = scanner.nextInt();
        
        if (num1 > num2) {
            System.out.println(num1 + " is greater than " + num2);
        } else if (num2 > num1) {
            System.out.println(num2 + " is greater than " + num1);
        } else {
            System.out.println("Both numbers are equal.");
        }
    }
}
