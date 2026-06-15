import java.text.NumberFormat;
import java.util.Locale;

/**
 * Represents a contractor submitting a bid for a Kastur Contractors sub-contract.
 *
 * Encapsulates the bidder's name, bid amount, and validity status.
 * A bid is considered VALID only when the bid amount is strictly greater than zero.
 *
 * Question 2 – OOP: Bidder class with encapsulated fields and behaviour.
 */
public class Bidder {

    // ── Private fields (encapsulation) ──────────────────────────────────────
    private final String name;
    private final double bidAmount;
    private final boolean valid;   // true only when bidAmount > 0

    /**
     * Creates a Bidder and automatically validates the bid amount.
     *
     * @param name      the contractor's name
     * @param bidAmount the submitted bid amount in UGX
     */
    public Bidder(String name, double bidAmount) {
        this.name      = name;
        this.bidAmount = bidAmount;
        this.valid     = bidAmount > 0;   // zero and negative bids are rejected
    }

    // ── Getters ─────────────────────────────────────────────────────────────

    public String  getName()      { return name; }
    public double  getBidAmount() { return bidAmount; }
    public boolean isValid()      { return valid; }

    /**
     * Returns a single formatted line summarising this bidder's entry.
     * Example: "Kato Engineering          UGX   12,500,000  [VALID]"
     */
    @Override
    public String toString() {
        NumberFormat fmt = NumberFormat.getNumberInstance(Locale.US);
        String status = valid ? "VALID" : "REJECTED (zero or negative)";
        return String.format("  %-24s UGX %15s   [%s]",
                name, fmt.format((long) bidAmount), status);
    }
}
