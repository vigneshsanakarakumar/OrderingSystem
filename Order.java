package two;

import java.util.ArrayList;
import java.util.List;

public class Order {
    private Table table;
    private List<OrderItem> items = new ArrayList<>();
    private boolean sentToKitchen = false;

    public Order(Table t) { this.table = t; }

    public void addItem(OrderItem oi) { items.add(oi); }
    public List<OrderItem> getItems() { return items; }

    public void sendToKitchen() { sentToKitchen = true; }
    public boolean isSentToKitchen() { return sentToKitchen; }
}
