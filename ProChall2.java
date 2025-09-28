import java.util.Scanner;
/**
 * ProChall2 class does
 * asks for user to enter first name, middle, and last
 * stores each name into a string
 * takes each first charactor for the initial
 * then displays each full name with the users initials
 *
 * @author Layipaun Wang
 * @version v1.0
 * @since 09-27-2025
 */
public class ProChall2 {
    public static void main(String[] args) {
        //add three String vars (ie firstName, middleName, lastName)
        String firstName, middleName, lastName;

        //add three char vars (ie firstInit, middleInit, lastInit)
        char firstInit, middleInit, lastInit;

        //create a new Scanner object
        Scanner sc = new Scanner(System.in);

        //Get input
        System.out.print("Enter your first name: ");
        firstName = sc.nextLine();

        System.out.print("Enter your middle name: ");
        middleName = sc.nextLine();

        System.out.print("Enter your last name: ");
        lastName = sc.nextLine();

        //create initials
        firstInit = firstName.charAt(0);
        middleInit = middleName.charAt(0);
        lastInit = lastName.charAt(0);

        //Print Output
        System.out.println("\nMy name is: " + firstName + " " + middleName + " " + lastName);
        System.out.println("My initials are: " + firstInit + middleInit + lastInit);

        sc.close();
    }
}