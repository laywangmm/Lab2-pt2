import java.util.Scanner;
/**
 * This is what ProChall12 does
 * 1) asks user for a city
 * 2) Displays length, upercase, lwoercase, and first character
 *
 * @author Layipaun Wang
 * @version v1.0
 * @since 09-27-2025
 */
public class ProgChall12 {
    public static void main(String[] args) {
    String city;
    //scanner object
    Scanner sc = new Scanner(System.in);
    //input
    System.out.print("Enter a city: ");
    city = sc.nextLine(); //reads the entire line
    //output
    System.out.println("The city entered has: " + city.length() + " chars");
        System.out.println("In upper case: " + city.toUpperCase());
        System.out.println("In lower case: " + city.toLowerCase());
        System.out.println("First character: " + city.charAt(0));
        
        sc.close();
}
}