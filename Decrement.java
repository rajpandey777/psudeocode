/* This program demonstrates the decrement operator 
Pseudocode:
DECLEARE X:INTEGER
READ X
DECREMENT X
PRINT X
*/
public class Decrement {
    public static void main(String[] args) {
        int x = 5;
        System.out.println("Original value of x: " + x);
        System.out.println("Value of x after pre-decrement: " + --x);
        System.out.println("Value of x after post-decrement: " + x--);
    }
}
