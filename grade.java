/* This program calculates the average mark of 5 subjects and assigns a grade based on the average.
Pseudocode:
DECLEARE CN, CD, PM, DBMS, ML: INTEGER
READ CN, CD, PM, DBMS, ML
Declare AVERAGE: REAL
AVERAGE = (CN + CD + PM + DBMS + ML) / 5.0
IF AVERAGE >= 90 THEN
    PRINT "Grade: A"
ELSE IF AVERAGE >= 80 THEN
    PRINT "Grade: B"
ELSE IF AVERAGE >= 70 THEN
    PRINT "Grade: C"
ELSE IF AVERAGE   >= 60 THEN
    PRINT "Grade: D"
ELSE
    PRINT "Grade: F"
END IF

 */
import java.util.Scanner;
public class grade {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the subject mark cn : ");
        int cn = scanner.nextInt();
        System.out.print("Enter the subject mark cd : ");
        int cd = scanner.nextInt();
        System.out.print("Enter the subject mark pm : ");
        int pm = scanner.nextInt();
        System.out.print("Enter the subject mark dbms : ");
        int dbms = scanner.nextInt();
        System.out.print("Enter the subject mark ml : ");
        int ml = scanner.nextInt();
        double average = (cn + cd + pm + dbms + ml) / 5.0;
        
        if (average >= 90) {
            System.out.println("Grade: A");
        } else if (average >= 80) {
            System.out.println("Grade: B");
        } else if (average >= 70) {
            System.out.println("Grade: C");
        } else if (average   >= 60) {
            System.out.println("Grade: D");
        } else {
            System.out.println("Grade: F");
        }
    }
}
