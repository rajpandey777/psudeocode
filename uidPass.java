/* This program checks if a username and password are correct
Pseudocode:
DECLEARE USERNAME:STRING
DECLEARE PASSWORD:STRING
READ USERNAME
READ PASSWORD
IF USERNAME == "TIT" THEN
    IF PASSWORD == "1234" THEN
        PRINT "Login successful!"
    ELSE
        PRINT "Incorrect password."
    END IF
ELSE
    PRINT "Username not found."
END IF

 */
import java.util.Scanner;
public class uidPass {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter your username: ");
        String username = scanner.nextLine();
        System.out.print("Enter your password: ");
        String password = scanner.nextLine();
        if(username=="TIT"){
            if(password=="1234"){
                System.out.println("Login successful!");
            } else {
                System.out.println("Incorrect password.");
            }
        } else {
            System.out.println("Username not found.");
        }
    }
}
