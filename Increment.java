/* This program demonstrates the increment operator 
Pseudocode:
DECLEARE X:INTEGER
READ X
INCREMENT X
PRINT X
*/
public class Increment {
    public static void main(String[] args) {
        int x = 5;
        System.out.println("Original value of x: " + x);
        System.out.println("Value of x after pre-increment: " + ++x);
        System.out.println("Value of x after post-increment: " + x++);
    }
}
