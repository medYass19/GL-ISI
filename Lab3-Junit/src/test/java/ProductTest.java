import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ProductTest {
    Product p = new Product(100, 0, 50);



   @Test
   void getStock(){
       assertTrue(p.getStock()==50 );
   }


    @Test
    void addProduct() {
        assertTrue(p.addProduct(20)==70);
    }

    @Test
    void purchase() {
        p.purchase(4);
        assertEquals(46, p.getStock());
        assertEquals(4, p.getQuantity());
   }

    @Test
    void calculateStockValue() {
        assertTrue(p.calculateStockValue()==5000);
    }

    @Test
    void updatePrice() {
    }

    @Test
    void displayInfo() {
    }

    @Test
    void main() {
    }
}