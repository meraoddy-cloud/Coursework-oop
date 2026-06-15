import java.util.ArrayList;
import java.util.Scanner;

/**
 * Kastur Contractors Ltd – Sub-Contract Bid Management System
 *
 * Question 2 – Parts (a) to (f):
 *   (a)  Accepts bids from 4 bidders; selects the LOWEST valid bid as winner.
 *   (b)  Rejects zero / negative bids; ensures at least one valid bid exists.
 *   (c)  Tracks all client payments received and all expenses incurred.
 *   (d)  Captures tender reference, contract value, and outstanding balance.
 *   (e)  Profit / Loss = Total Payments Received - Total Expenses Incurred.
 *   (f)  OOP model: Bidder class (bid selection) and Project class
 *        (financial tracking and profit/loss calculation).
 */
public class ContractorBiddingSystem {

    private static final Scanner scanner = new Scanner(System.in);

    // ═══════════════════════════════════════════════════════════════════════
    //  ENTRY POINT
    // ═══════════════════════════════════════════════════════════════════════

    public static void main(String[] args) {
        printHeader();

        // ── Step 1: Tender details ───────────────────────────────────────
        System.out.println("\n  >>> STEP 1: Tender / Project Details");
        System.out.println("  ============================================");
        System.out.print("  Enter Tender Reference Number  : ");
        String tenderRef = scanner.nextLine().trim();

        double contractValue = promptForAmount("  Enter Agreed Contract Value (UGX): ");

        // ── Step 2: Collect bids from 4 bidders ─────────────────────────
        System.out.println("\n  >>> STEP 2: Bid Collection (4 Bidders)");
        System.out.println("  ============================================");

        ArrayList<Bidder> bidders = new ArrayList<>();

        for (int i = 1; i <= 4; i++) {
            System.out.printf("%n  Bidder %d:%n", i);
            System.out.print("    Name             : ");
            String name = scanner.nextLine().trim();
            double amount = promptForBidAmount("    Bid Amount (UGX): ");

            Bidder bidder = new Bidder(name, amount);
            bidders.add(bidder);

            // Part (b): immediate feedback on invalid bids
            if (!bidder.isValid()) {
                System.out.println("    [REJECTED] Bid must be greater than zero.");
            }
        }

        // ── Step 3: Display submitted bids ──────────────────────────────
        System.out.println("\n  >>> STEP 3: All Submitted Bids");
        System.out.println("  ============================================");
        System.out.printf("  %-24s  %-18s  %s%n", "Bidder Name", "Bid Amount", "Status");
        System.out.println("  " + "-".repeat(60));
        for (Bidder b : bidders) {
            System.out.println(b);
        }

        // ── Step 4: Select the lowest valid bidder ───────────────────────
        Bidder winner = selectLowestValidBidder(bidders);

        // Part (b): ensure at least one valid bid exists
        if (winner == null) {
            System.out.println("\n  [ERROR] No valid bids were submitted.");
            System.out.println("  The contract cannot be awarded. Exiting.");
            scanner.close();
            return;
        }

        System.out.println("\n  >>> STEP 4: Bid Evaluation Result");
        System.out.println("  ============================================");
        System.out.printf("  WINNER : %s%n", winner.getName());
        System.out.printf("  BID    : UGX %,.0f (LOWEST VALID BID)%n", winner.getBidAmount());

        // Part (f): create Project object — OOP model
        Project project = new Project(tenderRef, contractValue,
                                      winner.getName(), winner.getBidAmount());

        // ── Step 5: Record client payments ──────────────────────────────
        System.out.println("\n  >>> STEP 5: Client Payments Received");
        System.out.println("  ============================================");
        int numPayments = promptForCount("  How many payment entries to record? ");
        for (int i = 1; i <= numPayments; i++) {
            double payment = promptForAmount(String.format("  Payment %d (UGX): ", i));
            project.addPayment(payment);
        }

        // ── Step 6: Record expenses incurred ────────────────────────────
        System.out.println("\n  >>> STEP 6: Expenses Incurred");
        System.out.println("  ============================================");
        int numExpenses = promptForCount("  How many expense entries to record? ");
        for (int i = 1; i <= numExpenses; i++) {
            double expense = promptForAmount(String.format("  Expense %d (UGX): ", i));
            project.addExpense(expense);
        }

        // ── Step 7: Final Project Report & Profit/Loss ──────────────────
        System.out.println("\n  >>> STEP 7: Financial Report Generation");
        project.printReport();

        System.out.println("\n  System shutdown completed successfully.");
        scanner.close();
    }

    // ═══════════════════════════════════════════════════════════════════════
    //  HELPER METHODS
    // ═══════════════════════════════════════════════════════════════════════

    /**
     * Part (a): Iterates through the list of bidders to find the one
     * with the LOWEST valid bid amount.
     *
     * @param bidders list of submitted bids
     * @return the winning Bidder, or null if no valid bids exist
     */
    private static Bidder selectLowestValidBidder(ArrayList<Bidder> bidders) {
        Bidder winner = null;
        for (Bidder b : bidders) {
            if (b.isValid()) {
                if (winner == null || b.getBidAmount() < winner.getBidAmount()) {
                    winner = b;
                }
            }
        }
        return winner;
    }

    // ── Input Validation ───────────────────────────────────────────────────

    private static double promptForBidAmount(String prompt) {
        return promptForNumericInput(prompt, false); // Bids can be zero/negative (handled by validation)
    }

    private static double promptForAmount(String prompt) {
        return promptForNumericInput(prompt, true);  // Payments/Expenses/Contracts must be positive
    }

    private static double promptForNumericInput(String prompt, boolean enforcePositive) {
        while (true) {
            System.out.print(prompt);
            try {
                double value = Double.parseDouble(scanner.nextLine().trim());
                if (enforcePositive && value < 0) {
                    System.out.println("    [ERROR] Amount cannot be negative. Please try again.");
                } else {
                    return value;
                }
            } catch (NumberFormatException e) {
                System.out.println("    [ERROR] Invalid input – please enter a valid number.");
            }
        }
    }

    private static int promptForCount(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                int value = Integer.parseInt(scanner.nextLine().trim());
                if (value < 0) {
                    System.out.println("    [ERROR] Count cannot be negative.");
                } else {
                    return value;
                }
            } catch (NumberFormatException e) {
                System.out.println("    [ERROR] Invalid input – please enter a whole number.");
            }
        }
    }

    // ── Header ────────────────────────────────────────────────────────────

    private static void printHeader() {
        System.out.println("  ============================================================");
        System.out.println("                  KASTUR CONTRACTORS LTD");
        System.out.println("             SUB-CONTRACT BID MANAGEMENT SYSTEM");
        System.out.println("  ============================================================");
    }
}
