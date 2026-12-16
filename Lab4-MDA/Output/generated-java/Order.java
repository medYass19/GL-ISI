import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Order {

    private int id;
    private LocalDate date;
    private List<OrderItem> contains;

    public Order() {
        this.contains = new ArrayList<>();
    }

    public int getId() {
        return this.id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public LocalDate getDate() {
        return this.date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public List<OrderItem> getContains() {
        return this.contains;
    }

    public void setContains(List<OrderItem> contains) {
        this.contains = contains;
    }

}