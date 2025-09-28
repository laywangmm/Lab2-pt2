import javax.swing.JOptionPane;
/**
 * ProgChall15 does this
 * 1) Asks user for shares and price per share
 * 2) calculates commission and total
 * 3) displays results in a dialog box
 *
 * @author Layipaun Wang
 * @version v1.0
 * @since 09-27-2025
 */
public class ProgChall15 {
    public static void main(String[] args) {
        //var
        final double COMM_RATE = 0.02; 
        String tempVar;
        double total, pricePerShareDouble, commission, totalCostShares;
        int numShares;
        
        // Input for number of shares
        tempVar = JOptionPane.showInputDialog("Enter number of shares purchased:");
        numShares = Integer.parseInt(tempVar);

        // Input for price per share
        tempVar = JOptionPane.showInputDialog("Enter price per share:");
        pricePerShareDouble = Double.parseDouble(tempVar);

        totalCostShares = numShares * pricePerShareDouble;
        commission = totalCostShares * COMM_RATE;
        total = totalCostShares + commission;

        // Output
        JOptionPane.showMessageDialog
        (null,String.format("Total cost of shares are: $%,.2f", totalCostShares) +
        String.format("\nCommission cost is: $%,.2f", commission) +
        String.format("\nTotal Cost is: $%,.2f", total));

        System.exit(0);
    }
}