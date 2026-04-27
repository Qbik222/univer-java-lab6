package warehouse;

import java.time.LocalDate;
import java.util.Objects;

/**
 * A product with an expiration date.
 */
public class PerishableItem extends WarehouseItem {
    private LocalDate expiryDate;

    public PerishableItem(String name, String sku, double weight, int quantity, double unitPrice, LocalDate expiryDate) {
        super(name, sku, weight, quantity, unitPrice);
        setExpiryDate(expiryDate);
    }

    /** Shorter form: no explicit price (0); expiry is required. */
    public PerishableItem(String name, String sku, double weight, int quantity, LocalDate expiryDate) {
        this(name, sku, weight, quantity, 0.0, expiryDate);
    }

    public LocalDate getExpiryDate() {
        return expiryDate;
    }

    public void setExpiryDate(LocalDate expiryDate) {
        if (expiryDate == null) {
            throw new IllegalArgumentException("Expiration date is required.");
        }
        this.expiryDate = expiryDate;
    }

    @Override
    public String getItemTypeLabel() {
        return "Perishable";
    }

    @Override
    public String displayInfo() {
        return super.displayInfo() + " | best before: " + getExpiryDate();
    }

    @Override
    public String toString() {
        return displayInfo();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        if (!super.equals(o)) {
            return false;
        }
        PerishableItem that = (PerishableItem) o;
        return Objects.equals(expiryDate, that.expiryDate);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), expiryDate);
    }
}
