package two;

import java.util.*;

public class RestaurantOrderingSystem {
    private static List<Table> tables = new ArrayList<>();
    private static List<MenuItem> menu = new ArrayList<>();
    private static Map<Integer, Order> orders = new HashMap<>();
    private static Scanner sc = new Scanner(System.in);

    static void addTable() {
        System.out.print("Table number: ");
        int num = sc.nextInt();
        tables.add(new Table(num));
        System.out.println("Table " + num + " added.");
    }

    static void addMenuItem() {
        System.out.print("Menu item ID: ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Name: ");
        String name = sc.nextLine();
        System.out.print("Price: ");
        double price = sc.nextDouble();
        menu.add(new MenuItem(id, name, price));
        System.out.println("Menu item " + name + " added.");
    }

    static void seatCustomer() {
        System.out.print("Seat table number: ");
        int num = sc.nextInt();
        Table t = tables.stream().filter(x -> x.getNumber() == num).findFirst().orElse(null);
        if (t == null) { System.out.println("Table not found."); return; }
        if (t.isOccupied()) { System.out.println("Table occupied."); return; }
        t.seat();
        System.out.println("Customer seated at Table " + num + ".");
    }

    static void createOrder() {
        System.out.print("Table number: ");
        int num = sc.nextInt();
        Table t = tables.stream().filter(x -> x.getNumber() == num).findFirst().orElse(null);
        if (t == null || !t.isOccupied()) { System.out.println("Table invalid or not occupied."); return; }

        Order o = new Order(t);
        orders.put(num, o);
        while (true) {
            displayMenu();
            System.out.print("Enter menu ID (0 to finish): ");
            int id = sc.nextInt();
            if (id == 0) break;
            MenuItem mi = menu.stream().filter(x -> x.getId() == id).findFirst().orElse(null);
            if (mi == null) { System.out.println("Invalid menu ID."); continue; }
            System.out.print("Quantity: ");
            int qty = sc.nextInt();
            o.addItem(new OrderItem(mi, qty));
        }
        System.out.println("Order created for table " + num + ".");
    }

    static void sendToKitchen() {
        System.out.print("Table number to send: ");
        int num = sc.nextInt();
        Order o = orders.get(num);
        if (o == null) { System.out.println("No order found."); return; }
        o.sendToKitchen();
        System.out.println("Order sent to kitchen:");
        for (OrderItem oi : o.getItems())
            System.out.println("- " + oi.getItem().getName() + " x" + oi.getQuantity());
    }

    static void generateBill() {
        System.out.print("Table number for bill: ");
        int num = sc.nextInt();
        Order o = orders.get(num);
        if (o == null) { System.out.println("No order."); return; }
        Bill b = new Bill(o);

        System.out.println("Bill for Table " + num + ":");
        for (OrderItem oi : o.getItems()) {
            System.out.println(oi.getItem().getName() + " x" + oi.getQuantity() + ": $" + oi.getTotal());
        }
        System.out.printf("Subtotal: $%.2f\n", b.getSubtotal());
        System.out.printf("Tax (12%%): $%.2f\n", b.getTax());
        System.out.printf("Service (7%%): $%.2f\n", b.getService());
        System.out.printf("Total: $%.2f\n", b.getTotal());
        System.out.println("Payment Status: " + (b.isPaid() ? "Paid" : "Unpaid"));

        System.out.print("Apply discount (enter amount or 0): ");
        double discount = sc.nextDouble();
        if (discount > 0) {
            b.applyDiscount(discount);
            System.out.printf("Discount: $%.2f\n", b.getDiscount());
            System.out.printf("New Total: $%.2f\n", b.getTotal());
        }
    }

    static void recordPayment() {
        System.out.print("Table number to pay: ");
        int num = sc.nextInt();
        Order o = orders.get(num);
        if (o == null) { System.out.println("No order for table."); return; }
        Bill b = new Bill(o);
        b.pay();
        Table t = tables.stream().filter(tt -> tt.getNumber() == num).findFirst().orElse(null);
        if (t != null) t.free();
        orders.remove(num);
        System.out.println("Payment complete. Table " + num + " now available.");
    }

    static void displayTablesMenu() {
        System.out.println("--Tables--");
        for (Table t : tables)
            System.out.println("Table " + t.getNumber() + ": " + (t.isOccupied() ? "Occupied" : "Available"));
        displayMenu();
    }

    static void displayMenu() {
        System.out.println("--Menu--");
        for (MenuItem m : menu)
            System.out.println(m);
    }

    public static void main(String[] args) {
        boolean running = true;
        while (running) {
            System.out.println("1.Add Table 2.Add Menu Item 3.Seat Customer 4.Create Order");
            System.out.println("5.Send to Kitchen 6.Generate Bill 7.Record Payment 8.Display Tables & Menu 9.Exit");
            System.out.print("Option: ");
            int choice = sc.nextInt();
            switch (choice) {
            case 1:
                addTable();
                break;
            case 2:
                addMenuItem();
                break;
            case 3:
                seatCustomer();
                break;
            case 4:
                createOrder();
                break;
            case 5:
                sendToKitchen();
                break;
            case 6:
                generateBill();
                break;
            case 7:
                recordPayment();
                break;
            case 8:
                displayTablesMenu();
                break;
            case 9:
                System.out.println("Exiting program...");
                running = false;
                break;
            default:
                System.out.println("Invalid option!");
        

             
            }
        }
    }
}
