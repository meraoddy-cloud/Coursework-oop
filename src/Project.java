import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Locale;

/**
 * Represents a sub-contract project awarded by Kastur Contractors Ltd.
 *
 * Tracks the awarded contract's financial position by recording all client
 * payments received and all expenses incurred. Computes the outstanding
 * balance and the final profit or loss on the project.
 *
 * Profit / Loss formula:
 *   Profit or Loss = Total Payments Received - Total Expenses Incurred
 *
 * Question 2 – OOP: Project class with encapsulated fields and behaviour.
 */
public class Project {

    // ── Private fields (encapsulation) ──────────────────────────────────────
    private final String tenderReference;
    private final double agreedContractValue;
    private final String winnerName;
    private final double winnerBid;

    private double outstandingBalance;           // reduces as payments arrive

    private final ArrayList<Double> payments  = new ArrayList<>();
    private final ArrayList<Double> expenses  = new ArrayList<>();

    /**
     * Creates a Project.
     * The outstanding balance is initialised to the full contract value.
     *
     * @param tenderReference     unique tender reference number
     * @param agreedContractValue the negotiated contract value in UGX
     * @param winnerName          name of the winning (lowest valid) bidder
     * @param winnerBid           the winning bid amount in UGX
     */
    public Project(String tenderReference, double agreedContractValue,
                   String winnerName, double winnerBid) {
        this.tenderReference     = tenderReference;
        this.agreedContractValue = agreedContractValue;
        this.winnerName          = winnerName;
        this.winnerBid           = winnerBid;
        this.outstandingBalance  = agreedContractValue;
    }

    // ── Financial transaction methods ────────────────────────────────────────

    /**
     * Records a client payment (deposit) received and reduces the
     * outstanding balance accordingly.
     *
     * @param amount payment amount in UGX (must be positive)
     */
    public void addPayment(double amount) {
        payments.add(amount);
        outstandingBalance -= amount;
    }

    /**
     * Records an expense incurred on the project
     * (e.g. materials, labour, transport).
     *
     * @param amount expense amount in UGX (must be positive)
     */
    public void addExpense(double amount) {
        expenses.add(amount);
    }

    // ── Computed values ──────────────────────────────────────────────────────

    /** @return sum of all client payments received */
    public double getTotalPayments() {
        double total = 0;
        for (double p : payments) total += p;
        return total;
    }

    /** @return sum of all expenses incurred */
    public double getTotalExpenses() {
        double total = 0;
        for (double e : expenses) total += e;
        return total;
    }

    /**
     * Computes profit or loss.
     * A positive result is a PROFIT; a negative result is a LOSS.
     *
     * @return Profit / Loss = Total Payments - Total Expenses
     */
    public double getProfitOrLoss() {
        return getTotalPayments() - getTotalExpenses();
    }

    /** @return the current outstanding balance owed by the client */
    public double getOutstandingBalance() { return outstandingBalance; }

    // ── Report display ───────────────────────────────────────────────────────

    /**
     * Prints the complete project financial report to the console,
     * including tender details, payments, expenses, balance, and profit/loss.
     */
    public void printReport() {
        NumberFormat fmt = NumberFormat.getNumberInstance(Locale.US);
        double profitLoss = getProfitOrLoss();

        System.out.println();
        System.out.println("  ============================================================");
        System.out.println("         KASTUR CONTRACTORS LTD – PROJECT FINANCIAL REPORT");
        System.out.println("  ============================================================");
        System.out.printf( "  Tender Reference   : %s%n",       tenderReference);
        System.out.printf( "  Winning Bidder     : %s%n",       winnerName);
        System.out.printf( "  Winning Bid        : UGX %s%n",   fmt.format((long) winnerBid));
        System.out.printf( "  Agreed Contract    : UGX %s%n",   fmt.format((long) agreedContractValue));
        System.out.println("  ------------------------------------------------------------");
        System.out.printf( "  Total Payments In  : UGX %s%n",   fmt.format((long) getTotalPayments()));
        System.out.printf( "  Total Expenses     : UGX %s%n",   fmt.format((long) getTotalExpenses()));
        System.out.printf( "  Outstanding Balance: UGX %s%n",   fmt.format((long) outstandingBalance));
        System.out.println("  ------------------------------------------------------------");

        if (profitLoss >= 0) {
            System.out.printf("  RESULT  >>>  PROFIT : UGX %s%n", fmt.format((long) profitLoss));
        } else {
            System.out.printf("  RESULT  >>>  LOSS   : UGX %s%n", fmt.format((long) Math.abs(profitLoss)));
        }

        System.out.println("  ============================================================");
    }
}
