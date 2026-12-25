package Products;

public abstract class Product {

    private final String id;
    private final String name;
    private double basePrice;

    protected Product(String id, String name, double basePrice) {
        if (id == null || id.isBlank() ){
            throw new IllegalArgumentException("Products.Product id must not be null or blank.");
        }

        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Products.Product name must not be null or blank.");
        }

        if (!(basePrice > 0)) {
            throw new IllegalArgumentException("Products.Product basePrice must be greater than 0.");
        }

        this.id = id;
        this.name = name;
        this.basePrice = basePrice;
    }

    public String getName() {
        return name;
    }

    public double getBasePrice() {
        return basePrice;
    }

    public String getId() {
        return id;
    }

    protected void validateQuantity(int quantity) {
        if (quantity < 1) {
            throw new IllegalArgumentException("Quantity must be at least 1.");
        }
    }
    public abstract double calculateItemTotal(int quantity);
    public abstract String getPricingNote();

}
