public class Canteen {
    private String canteenName;
    private MenuItem[] menuList;
    private int menuCount;
    private int totalCompletedOrders;

    public Canteen(String canteenName) {
        this.canteenName = canteenName;
        this.menuList = new MenuItem[50];
        this.menuCount = 0;
        this.totalCompletedOrders = 0;
    }

    public String getCanteenName() {
        return canteenName;
    }

    public int getTotalCompletedOrders() {
        return totalCompletedOrders;
    }

    public void addMenu(MenuItem item) {
        if (menuCount < 50) {
            menuList[menuCount++] = item;
        }
    }

    public void displayAvailableMenu() {
        System.out.println("=== Available Menu ===");
        for (int i = 0; i < menuCount; i++) {
            if (menuList[i].isAvailable()) {
                menuList[i].displayInfo();
            }
        }
    }

    public void displayMenuByCategory(String category) {
        System.out.println("=== " + category + " Menu ===");
        for (int i = 0; i < menuCount; i++) {
            if (menuList[i].getCategory().equalsIgnoreCase(category)) {
                menuList[i].displayInfo();
            }
        }
    }

    public MenuItem searchMenuByName(String name) {
        for (int i = 0; i < menuCount; i++) {
            if (menuList[i].getName().equalsIgnoreCase(name)) {
                return menuList[i];
            }
        }
        return null;
    }

    public Order createOrder(String orderId, Customer customer) {
        return new Order(orderId, customer);
    }

    public void completeOrder(Order order) {
        if (order.processOrder()) {
            totalCompletedOrders++;
            System.out.println("Order completed!");
        } else {
            System.out.println("Order failed!");
        }
    }

    public void displaySummary() {
        System.out.println("Canteen: " + canteenName);
        System.out.println("Total Menu: " + menuCount);
        System.out.println("Completed Orders: " + totalCompletedOrders);
    }
}