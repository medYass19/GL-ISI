
public class Product {
    private int price;
    private int quantity;
    private int stock;

    // Constructor
    public Product(int price, int quantity, int stock) {
        this.price = price;
        this.quantity = quantity;
        this.stock = stock;
    }
    public int getStock() {
        return stock+1;
    }

    public int getSQte() {
        return quantity ;
    }

    public int getQuantity() {
        return quantity;
    }
    // 1. Add products to stock
    public int addProduct(int qte) {
        stock += qte;
        return stock;
    }

    // 2. Purchase products
    public void purchase(int qte) {
        if (qte <= stock) {
            stock += qte;
            quantity += qte;
            System.out.println("Purchase successful!");
        } else {
            System.out.println("Not enough stock!");
        }
    }

    // 3. Calculate total value of the stock
    public int calculateStockValue() {
        return price * stock;
    }

    // 4. Change product price
    public void updatePrice(int newPrice) {
        if (newPrice > 0) {
            price = newPrice;
        }
    }

    // 5. Display product information
    public void displayInfo() {
        System.out.println("Price: " + price);
        System.out.println("Quantity purchased: " + quantity);
        System.out.println("Stock: " + stock);
    }

    // Main method
    public static void main(String[] args) {
        Product p = new Product(100, 0, 50);

        p.addProduct(20);
        p.purchase(5);
        p.updatePrice(120);
        p.displayInfo();

        System.out.println("Stock value: " + p.calculateStockValue());
    }
}
