package warehouse;

import java.util.Objects;

/**
 * Fragile cargo with a fragility level from 1 to 5.
 */
public class FragileItem extends WarehouseItem {
    private int fragilityLevel;

    public FragileItem(String name, String sku, double weight, int quantity, double unitPrice, int fragilityLevel) {
        super(name, sku, weight, quantity, unitPrice);
        setFragilityLevel(fragilityLevel);
    }

    /** quantity and price default to 0; fragility level is required. */
    public FragileItem(String name, String sku, double weight, int fragilityLevel) {
        super(name, sku, weight, 0, 0.0);
        setFragilityLevel(fragilityLevel);
    }

    public int getFragilityLevel() {
        return fragilityLevel;
    }

    public void setFragilityLevel(int fragilityLevel) {
        if (fragilityLevel < 1 || fragilityLevel > 5) {
            throw new IllegalArgumentException("Fragility level must be between 1 and 5.");
        }
        this.fragilityLevel = fragilityLevel;
    }

    @Override
    public String getItemTypeLabel() {
        return "Fragile";
    }

    @Override
    public String displayInfo() {
        return super.displayInfo() + " | fragility: " + getFragilityLevel() + "/5";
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
        FragileItem that = (FragileItem) o;
        return fragilityLevel == that.fragilityLevel;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), fragilityLevel);
    }
}
