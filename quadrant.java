/* This program determines the quadrant of a point in the Cartesian coordinate system based on its x and y coordinates.
Pseudocode:
DECLEARE X:INTEGER
DECLEARE Y:INTEGER
READ X
READ Y
IF X > 0 AND Y > 0 THEN
    PRINT "The point is in the first quadrant"
ELSE IF X < 0 AND Y > 0 THEN
    PRINT "The point is in the second quadrant"
ELSE IF X < 0 AND Y < 0 THEN
    PRINT "The point is in the third quadrant"
ELSE IF X > 0 AND Y < 0 THEN
    PRINT "The point is in the fourth quadrant"
ELSE
    PRINT "The point is on the origin or on the axes"
END IF

 */
import java.util.Scanner;
public class quadrant {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int x,y;
        System.out.println("Enter the value of x and y:");
        x=sc.nextInt();
        y=sc.nextInt();
        if(x>0 && y>0){
            System.out.println("The point is in the first quadrant");
        }
        else if(x<0 && y>0){
            System.out.println("The point is in the second quadrant");
        }
        else if(x<0 && y<0){
            System.out.println("The point is in the third quadrant");
        }
        else if(x>0 && y<0){
            System.out.println("The point is in the fourth quadrant");
        }
        else{
            System.out.println("The point is on the origin or on the axes");
        }
        
    }
}
