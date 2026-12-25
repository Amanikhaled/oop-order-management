import Products.Product;

public class orderItem {

    private static final int MIN_QUANTITY = 1;
    private static final int MAX_QUANTITY = 50;

    private final Product product;
    private int quantity;

    public orderItem(Product product, int quantity) {
        if (product == null) {
            throw new IllegalArgumentException("Product must not be null.");
        }
        if (quantity < MIN_QUANTITY || quantity > MAX_QUANTITY) {
            throw new IllegalArgumentException("Quantity must be between 1 and 50.");
        }
        this.product = product;
        this.quantity = quantity;
    }

    public Product getProduct() {
        return product;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getTotal(){
        return product.calculateItemTotal(quantity);
    }

    public void increaseQuantity(int extra){
        if (extra < 1) {
            throw new IllegalArgumentException("Extra quantity must be at least 1.");
        }
        if (quantity + extra > MAX_QUANTITY) {
            throw new IllegalArgumentException("Quantity must not exceed 50.");
        }
        quantity += extra;
    }
}
