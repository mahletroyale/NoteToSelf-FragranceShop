

import java.math.BigDecimal;
public class FragranceNote {

    private String name;
    private String type;
    private int quantity;

    public FragranceNote(String name, String type) {

        this(name, type, 1);
    }

    public FragranceNote(String name, String type, int quantity) {

        this.name = name;
        if (!type.equalsIgnoreCase("Regular")
                && !type.equalsIgnoreCase("Premium")) {

            throw new IllegalArgumentException(
                    "Invalid fragrance note type.");
        }

        this.type = type;
        setQuantity(quantity);
    }

    public String getName() {

        return name;
    }

    public String getType() {

        return type;
    }

    public int getQuantity() {

        return quantity;
    }

    public void setQuantity(int quantity) {

        if (quantity < 1) {

            throw new IllegalArgumentException(
                    "Quantity must be at least 1.");
        }

        this.quantity = quantity;
    }

    // Calculates price of fragrance notes

    public BigDecimal getPrice() {
        if (type.equalsIgnoreCase("Regular")) {
            return new BigDecimal("0.00");
        }

        BigDecimal premiumPrice = new BigDecimal("5.00");
        BigDecimal extraPrice = new BigDecimal("2.50");

        int extraQuantity = quantity - 1;
        BigDecimal extraCost = extraPrice.multiply(BigDecimal.valueOf(extraQuantity));

        return premiumPrice.add(extraCost);
    }

    @Override
    public String toString() {
        return name + " (" + type + ")" + " x" + quantity + " - $" + getPrice().setScale(2);
    }
}
