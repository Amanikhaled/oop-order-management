package Products;

public class BulkProduct extends Product {

    private final int bulkThreshold;
    private final double discountPercent;

    public BulkProduct(String id, String name, double basePrice, int bulkThreshold, double discountPercent) {
        super(id, name, basePrice);
        if(bulkThreshold < 2){
            throw new IllegalArgumentException("bulkThreshold must be atleast 2");

        }
        if (!(discountPercent > 0 && discountPercent <= 50)) {
            throw new IllegalArgumentException("Discount percent must be greater than 0 and at most 50.");
        }

        this.bulkThreshold= bulkThreshold;
        this.discountPercent =discountPercent;
    }

    public double getDiscountPercent() {
        return discountPercent;
    }

    public int getBulkThreshold() {
        return bulkThreshold;
    }

    public double calculateItemTotal(int quantity){
        validateQuantity(quantity);
        double total = getBasePrice() * quantity;
        if (quantity >= bulkThreshold) {
            total -= total * discountPercent / 100;
        }
        return total;
    }

    @Override
    public String getPricingNote() {
        String percent = (discountPercent == Math.floor(discountPercent))
                ? String.valueOf((int) discountPercent)
                : String.valueOf(discountPercent);
        return percent + "% off when buying " + bulkThreshold + " or more";
    }
}
