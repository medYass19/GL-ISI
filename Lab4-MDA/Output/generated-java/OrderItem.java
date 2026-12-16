public class OrderItem {

    private int quantity;
    private Product references;

    public OrderItem() {
    }

    public int getQuantity() {
        return this.quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public Product getReferences() {
        return this.references;
    }

    public void setReferences(Product references) {
        this.references = references;
    }

}