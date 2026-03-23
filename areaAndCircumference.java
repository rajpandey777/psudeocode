/* This program calculates the area and circumference of a circle
Pseudocode:
DECLEARE R:REAL
DECLEARE Area:REAL
DECLEARE Circumference:REAL
READ R
Area = 3.14 * R * R
Circumference = 2 * 3.14 * R
PRINT Area
PRINT Circumference
*/

import java.util.Scanner;
public class areaAndCircumference {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the radius of the circle: ");
        double r = scanner.nextDouble();
        double area = 3.14 * r * r;
        double circumference = 2 * 3.14 * r;
        System.out.println("The area of the circle is: " + area);
        System.out.println("The circumference of the circle is: " + circumference);
    }
}
