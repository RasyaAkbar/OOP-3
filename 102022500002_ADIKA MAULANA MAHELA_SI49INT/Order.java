public class Order {
    private String orderId;
    private Customer customer;
    private MenuItem[] items;
    private int itemCount;
    private String status;

    public Order(String orderId, Customer customer) {
        this.orderId = orderId;
        this.customer = customer;
        this.items = new MenuItem[10];
        this.itemCount = 0;
        this.status = "PENDING";
    }

    public String getOrderId() {
        return orderId;
    }

    public Customer getCustomer() {
        return customer;
    }

    public String getStatus() {
        return status;
    }

    public int getItemCount() {
        return itemCount;
    }

    public boolean addItem(MenuItem item) {
        if (!status.equals("PENDING")) {
            System.out.println("Cannot add item, order not pending!");
            return false;
        }

        if (itemCount >= 10) {
            System.out.println("Order is full!");
            return false;
        }

        if (!item.isAvailable()) {
            System.out.println("Item out of stock!");
            return false;
        }

        items[itemCount++] = item;
        return true;
    }

    public double calculateTotal() {
        double total = 0;
        for (int i = 0; i < itemCount; i++) {
            total += items[i].getPrice();
        }
        return total;
    }

    public boolean processOrder() {
        double total = calculateTotal();

        if (!customer.pay(total)) {
            return false;
        }

        for (int i = 0; i < itemCount; i++) {
            items[i].reduceStock();
        }

        customer.addPoints(itemCount);
        status = "COMPLETED";
        return true;
    }

    public void cancelOrder() {
        if (status.equals("COMPLETED")) {
            System.out.println("Cannot cancel completed order!");
        } else {
            status = "CANCELLED";
        }
    }

    public void displayOrder() {
        System.out.println("Order ID: " + orderId);
        System.out.println("Customer: " + customer.getName());

        for (int i = 0; i < itemCount; i++) {
            System.out.println("- " + items[i].getName() + " Rp" + items[i].getPrice());
        }

        System.out.println("Total: Rp" + calculateTotal());
        System.out.println("Status: " + status);
    }
}