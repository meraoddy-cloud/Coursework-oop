import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Scanner;

/**
 * NWSC Automated Water Billing System
 *
 * Question 1 – Parts (a) to (f):
 *   (a-c) Single-customer bill using if-else-if band determination.
 *   (d)   Six-customer loop with billing summary (band counts, total
 *         revenue, average bill).
 *   (e)   Customer class with encapsulation; customers stored in an
 *         ArrayList and iterated for the summary.
 *   (f)   Exception handling: invalid / negative input is caught and
 *         the user is re-prompted instead of the program crashing.
 */
public class WaterBillingSystem {

    private static final Scanner scanner = new Scanner(System.in);

    // ═══════════════════════════════════════════════════════════════════════
    //  ENTRY POINT
    // ═══════════════════════════════════════════════════════════════════════

    public static void main(String[] args) {
        printHeader();

        // ── Parts (a)–(c): single customer ──────────────────────────────
        System.out.println("\n  >>> PART A-C: Single Customer Bill");
        System.out.println("  ============================================");
        runSingleCustomer();

        // ── Parts (d)–(f): six customers with loop and summary ───────────
        System.out.println("\n\n  >>> PART D-F: Six-Customer Billing & Summary");
        System.out.println("  ============================================");
        runSixCustomers();

        System.out.println("\n  Thank you for using the NWSC Billing System.");
        scanner.close();
    }

    // ═══════════════════════════════════════════════════════════════════════
    //  PART A–C  –  Single Customer
    // ═══════════════════════════════════════════════════════════════════════

    /**
     * Prompts for one customer's name and monthly consumption,
     * determines the tariff band using if-else-if, computes the
     * bill, and displays the result.
     */
    private static void runSingleCustomer() {
        System.out.print("\n  Enter customer name: ");
        String name = scanner.nextLine().trim();

        double consumption = promptForConsumption("  Enter monthly consumption (m3): ");

        // Determine tariff band, rate, and fixed charge using if-else-if
        String band;
        double rate, fixedCharge;

        if (consumption >= 0 && consumption <= 5) {
            band = "LIFELINE";       rate = 1_000;  fixedCharge = 2_000;
        } else if (consumption <= 20) {
            band = "DOMESTIC LOW";   rate = 2_500;  fixedCharge = 4_000;
        } else if (consumption <= 50) {
            band = "DOMESTIC HIGH";  rate = 3_800;  fixedCharge = 7_500;
        } else if (consumption <= 100) {
            band = "COMMERCIAL";     rate = 4_500;  fixedCharge = 15_000;
        } else if (consumption <= 300) {
            band = "INDUSTRIAL";     rate = 5_200;  fixedCharge = 40_000;
        } else {
            band = "INSTITUTIONAL";  rate = 6_000;  fixedCharge = 90_000;
        }

        double totalBill = (consumption * rate) + fixedCharge;
        NumberFormat fmt = NumberFormat.getNumberInstance(Locale.US);

        System.out.println();
        System.out.println("  ============================================");
        System.out.println("          NWSC MONTHLY WATER BILL");
        System.out.println("  ============================================");
        System.out.printf( "  Name         : %s%n",       name);
        System.out.printf( "  Consumption  : %.2f m3%n",  consumption);
        System.out.printf( "  Band         : %s%n",       band);
        System.out.printf( "  Rate / m3    : UGX %s%n",   fmt.format((long) rate));
        System.out.printf( "  Fixed Charge : UGX %s%n",   fmt.format((long) fixedCharge));
        System.out.println("  --------------------------------------------");
        System.out.printf( "  TOTAL BILL   : UGX %s%n",   fmt.format((long) totalBill));
        System.out.println("  ============================================");
    }

    // ═══════════════════════════════════════════════════════════════════════
    //  PARTS D–F  –  Six Customers with Loop, ArrayList & Summary
    // ═══════════════════════════════════════════════════════════════════════

    /**
     * Part (d): loops through 6 customers using a for-loop.
     * Part (e): each customer is stored as an encapsulated Customer object
     *           in an ArrayList; the ArrayList is iterated for the summary.
     * Part (f): invalid input is handled by promptForConsumption().
     */
    private static void runSixCustomers() {

        // Part (e): ArrayList to store Customer objects
        ArrayList<Customer> customers = new ArrayList<>();

        // Part (d): for-loop to accept 6 customers
        for (int i = 1; i <= 6; i++) {
            System.out.printf("%n  -- Customer %d of 6 --%n", i);
            System.out.print("  Enter customer name: ");
            String name = scanner.nextLine().trim();
            double consumption = promptForConsumption("  Enter monthly consumption (m3): ");

            // Part (e): create Customer object (encapsulated class)
            Customer customer = new Customer(name, consumption);
            customers.add(customer);
            customer.printBill();
        }

        // ── Billing Summary ──────────────────────────────────────────────
        // Band counters
        int lifeline = 0, domLow = 0, domHigh = 0,
            commercial = 0, industrial = 0, institutional = 0;
        double totalRevenue = 0;

        // Part (e): iterate over the ArrayList to compute summary values
        for (Customer c : customers) {
            totalRevenue += c.getTotalBill();
            switch (c.getBand()) {
                case "LIFELINE":       lifeline++;      break;
                case "DOMESTIC LOW":   domLow++;        break;
                case "DOMESTIC HIGH":  domHigh++;       break;
                case "COMMERCIAL":     commercial++;    break;
                case "INDUSTRIAL":     industrial++;    break;
                case "INSTITUTIONAL":  institutional++; break;
            }
        }

        double averageBill = totalRevenue / customers.size();
        NumberFormat fmt = NumberFormat.getNumberInstance(Locale.US);

        System.out.println();
        System.out.println("  ============================================");
        System.out.println("         MONTHLY BILLING SUMMARY");
        System.out.println("  ============================================");
        System.out.println("  Band Distribution:");
        System.out.printf( "    %-20s : %d customer(s)%n", "LIFELINE",      lifeline);
        System.out.printf( "    %-20s : %d customer(s)%n", "DOMESTIC LOW",  domLow);
        System.out.printf( "    %-20s : %d customer(s)%n", "DOMESTIC HIGH", domHigh);
        System.out.printf( "    %-20s : %d customer(s)%n", "COMMERCIAL",    commercial);
        System.out.printf( "    %-20s : %d customer(s)%n", "INDUSTRIAL",    industrial);
        System.out.printf( "    %-20s : %d customer(s)%n", "INSTITUTIONAL", institutional);
        System.out.println("  --------------------------------------------");
        System.out.printf( "  Total Revenue  : UGX %s%n",  fmt.format((long) totalRevenue));
        System.out.printf( "  Average Bill   : UGX %s%n",  fmt.format((long) averageBill));
        System.out.println("  ============================================");
    }

    // ═══════════════════════════════════════════════════════════════════════
    //  PART F  –  Exception Handling Helper
    // ═══════════════════════════════════════════════════════════════════════

    /**
     * Prompts the user for a non-negative numeric consumption value.
     *
     * Part (f): A try-catch block catches NumberFormatException for
     * non-numeric input. Negative values are rejected with a clear message.
     * The user is re-prompted until a valid value is entered.
     *
     * @param prompt the message displayed to the user
     * @return a valid consumption value >= 0
     */
    private static double promptForConsumption(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                double value = Double.parseDouble(scanner.nextLine().trim());
                if (value < 0) {
                    System.out.println("  [ERROR] Consumption cannot be negative. Please try again.");
                } else {
                    return value;
                }
            } catch (NumberFormatException e) {
                System.out.println("  [ERROR] Invalid input – please enter a number (e.g. 35 or 12.5).");
            }
        }
    }

    // ── Header ────────────────────────────────────────────────────────────

    private static void printHeader() {
        System.out.println("  ============================================================");
        System.out.println("     NATIONAL WATER AND SEWERAGE CORPORATION (NWSC)");
        System.out.println("          AUTOMATED WATER BILLING SYSTEM");
        System.out.println("  ============================================================");
    }
}
