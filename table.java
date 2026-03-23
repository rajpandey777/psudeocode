/* This program prints the multiplication table for a given number 
pseudocode:
DECLEARE NUMBER:INTEGER
READ NUMBER
FOR I = 1 TO 10 DO
    PRINT NUMBER " x " I " = " (NUMBER * I)
END FOR
*/
public class table {
    public static void main(String[] args) {
        int number = 5; // You can change this to any number you want
        System.out.println("Multiplication Table for " + number);
        for (int i = 1; i <= 10; i++) {
            System.out.println(number + " x " + i + " = " + (number * i));
        }
    }
}
