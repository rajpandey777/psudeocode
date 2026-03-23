/* This program calculates the square and cube of a number
Pseudocode:
DECLEARE X:INTEGER
DECLEARE Sq:INTEGER
DECLEARE Cu:INTEGER
READ X
Sq = X * X
Cu = X * X * X
PRINT Sq
PRINT Cu
*/

import java.util.Scanner;
public class squareAndCube {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = scanner.nextInt();
        int square = num * num;
        int cube = num * num * num;
        System.out.println("The square of " + num + " is: " + square);
        System.out.println("The cube of " + num + " is: " + cube);
    }
}
