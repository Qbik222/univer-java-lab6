package warehouse;

import java.util.Objects;

/**
 * Base class for a warehouse line item. All fields are private; use getters and setters.
 * Demonstrates constructor overloading and polymorphic display via {@link #displayInfo()}.
 */
public class WarehouseItem {
    private String name;
    private String sku;
    private double weight;
    private int quantity;
    private double unitPrice;

    /** Full constructor. */
    public WarehouseItem(String name, String sku, double weight, int quantity, double unitPrice) {
        this.name = name == null ? "" : name;
        this.sku = sku == null ? "" : sku;
        setWeight(weight);
        setQuantity(quantity);
        setUnitPrice(unitPrice);
    }

    /** name, sku, weight, quantity — default price 0. */
    public WarehouseItem(String name, String sku, double weight, int quantity) {
        this(name, sku, weight, quantity, 0.0);
    }

    /** name and sku only: default weight 0.1 kg, quantity 0, price 0. */
    public WarehouseItem(String name, String sku) {
        this(name, sku, 0.1, 0, 0.0);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Product name cannot be empty.");
        }
        this.name = name.trim();
    }

    public String getSku() {
        return sku;
    }

    public void setSku(String sku) {
        if (sku == null || sku.isBlank()) {
            throw new IllegalArgumentException("SKU (article code) cannot be empty.");
        }
        this.sku = sku.trim();
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        if (weight <= 0) {
            throw new IllegalArgumentException("Weight must be positive.");
        }
        this.weight = weight;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        if (quantity < 0) {
            throw new IllegalArgumentException("On-hand quantity cannot be negative.");
        }
        this.quantity = quantity;
    }

    public double getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(double unitPrice) {
        if (unitPrice < 0) {
            throw new IllegalArgumentException("Unit price cannot be negative.");
        }
        this.unitPrice = unitPrice;
    }

    /**
     * Type label for the "Type" column in the table (overridden in subclasses).
     */
    public String getItemTypeLabel() {
        return "Standard";
    }

    /**
     * Human-readable line for output (subclasses add their own fields).
     */
    public String displayInfo() {
        return String.format(
                "%s | SKU: %s | weight: %.2f kg | qty: %d | price: %.2f / unit | type: %s",
                getName(), getSku(), getWeight(), getQuantity(), getUnitPrice(), getItemTypeLabel()
        );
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
        WarehouseItem that = (WarehouseItem) o;
        return Objects.equals(sku, that.sku);
    }

    @Override
    public int hashCode() {
        return Objects.hash(sku);
    }
}
