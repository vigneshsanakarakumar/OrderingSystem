package two;

public class Bill {
    private Order order;
    private final double tax = 0.12;
    private final double service = 0.07;
    private double discount = 0.00;
    private boolean paid = false;

    public Bill(Order order) {
        this.order = order;
    }

    public double getSubtotal() {
        return order.getItems().stream().mapToDouble(OrderItem::getTotal).sum();
    }

    public double getTax() { return getSubtotal() * tax; }
    public double getService() { return getSubtotal() * service; }
    public double getDiscount() { return discount; }

    public double getTotal() {
        return getSubtotal() + getTax() + getService() - getDiscount();
    }

    public boolean isPaid() { return paid; }

    public void applyDiscount(double amount) { discount = amount; }

    public void pay() { paid = true; }
}
