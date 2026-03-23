/* This program demonstrates the use of a for loop to repeat a block of code a specific number of times     
Decleare I:INTEGER
set I = 1
repeat  I < 10
    PRINT "This is repetition number: " + (I + 1)
    INCREMENT I
    until I >= 10
repeat I >= 1
    PRINT "This is repetition number: " + (I - 1)
    DECREMENT I
    until I < 1
end repeat
*/
public class repeat {
    public static void main(String[] args) {
        for (int i = 1; i <10;i++) {
            System.out.println("This is repetition number: " + (i + 1));
        }
        for (int i = 9; i >= 1; i--){
            System.out.println("This is repetition number: " + (i - 1));
        }
    }
}
