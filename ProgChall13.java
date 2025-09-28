import java.util.Scanner;
/**
 * ProgChall13 does
 * 1) Asks users for meal amount
 * 2) Calculates the tax, tip, and total
 *
 * @author Layipaun Wang
 * @version v1.o
 * @since 09-27-2025
 */
public class ProgChall13 {
    public static void main(String[] args) {
        //Constants
        final double TAX = 0.0675; 
        final double TIP = 0.20;
        
        //variables
        double meal,taxAmount, tipAmount, total;
        
        //scanner object
        Scanner sc = new Scanner(System.in);
        
        //input
        System.out.print("Enter meal amount: $");
        meal = sc.nextDouble();
        
        taxAmount = meal * TAX;
        tipAmount = meal * TIP;
        total = meal + taxAmount + tipAmount;
        
        //output
        System.out.printf("\nThe tax is: $%,.2f", taxAmount);
        System.out.printf("\nThe tip amount is: $%,.2f", tipAmount);
        System.out.printf("\nThe meal cost with tax and tip is: $%,.2f\n", total);
        
        sc.close();
    }
}