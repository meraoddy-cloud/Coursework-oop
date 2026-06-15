import java.text.NumberFormat;
import java.util.Locale;

/**
 * Represents an NWSC water customer.
 *
 * Encapsulates the customer's name, monthly water consumption, and all
 * billing details. The applicable tariff band, rate, and total bill are
 * computed automatically when a Customer object is created.
 *
 * Question 1 – Part (e): OOP refactoring with encapsulation.
 */
public class Customer {

    // ── Private fields (encapsulation) ──────────────────────────────────────
    private final String name;
    private final double consumption;  // monthly usage in cubic metres (m3)
    private String band;
    private double ratePerM3;
    private double fixedCharge;
    private double totalBill;

    /**
     * Creates a Customer and immediately computes the monthly water bill
     * using the NWSC banded tariff structure.
     *
     * @param name        the customer's full name
     * @param consumption monthly water consumption in cubic metres (m3)
     */
    public Customer(String name, double consumption) {
        this.name        = name;
        this.consumption = consumption;
        computeBill();
    }

    /**
     * Determines the tariff band using if-else-if control statements
     * and calculates the total monthly bill.
     *
     * Formula: Total Bill = (consumption x rate per m3) + fixed service charge
     */
    private void computeBill() {
        if (consumption >= 0 && consumption <= 5) {
            band        = "LIFELINE";
            ratePerM3   = 1_000;
            fixedCharge = 2_000;
        } else if (consumption <= 20) {
            band        = "DOMESTIC LOW";
            ratePerM3   = 2_500;
            fixedCharge = 4_000;
        } else if (consumption <= 50) {
            band        = "DOMESTIC HIGH";
            ratePerM3   = 3_800;
            fixedCharge = 7_500;
        } else if (consumption <= 100) {
            band        = "COMMERCIAL";
            ratePerM3   = 4_500;
            fixedCharge = 15_000;
        } else if (consumption <= 300) {
            band        = "INDUSTRIAL";
            ratePerM3   = 5_200;
            fixedCharge = 40_000;
        } else {
            band        = "INSTITUTIONAL";
            ratePerM3   = 6_000;
            fixedCharge = 90_000;
        }

        totalBill = (consumption * ratePerM3) + fixedCharge;
    }

    // ── Getters ─────────────────────────────────────────────────────────────

    public String getName()        { return name; }
    public double getConsumption() { return consumption; }
    public String getBand()        { return band; }
    public double getRatePerM3()   { return ratePerM3; }
    public double getFixedCharge() { return fixedCharge; }
    public double getTotalBill()   { return totalBill; }

    /**
     * Prints a neatly formatted monthly water bill to the console.
     */
    public void printBill() {
        NumberFormat fmt = NumberFormat.getNumberInstance(Locale.US);
        System.out.println();
        System.out.println("  ============================================");
        System.out.println("          NWSC MONTHLY WATER BILL");
        System.out.println("  ============================================");
        System.out.printf( "  Name         : %s%n",        name);
        System.out.printf( "  Consumption  : %.2f m3%n",   consumption);
        System.out.printf( "  Band         : %s%n",        band);
        System.out.printf( "  Rate / m3    : UGX %s%n",    fmt.format((long) ratePerM3));
        System.out.printf( "  Fixed Charge : UGX %s%n",    fmt.format((long) fixedCharge));
        System.out.println("  --------------------------------------------");
        System.out.printf( "  TOTAL BILL   : UGX %s%n",    fmt.format((long) totalBill));
        System.out.println("  ============================================");
    }
}
