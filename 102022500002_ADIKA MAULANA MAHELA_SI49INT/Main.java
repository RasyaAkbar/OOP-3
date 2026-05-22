public class Main {
    public static void main(String[] args) {

        // 1. Initialize Canteen
        Canteen canteen = new Canteen("GarudaEats Canteen");

        // 2. Add Menu
        MenuItem m1 = new MenuItem("Nasi Goreng", 15000, "Food", 5);
        MenuItem m2 = new MenuItem("Mie Ayam", 12000, "Food", 5);
        MenuItem m3 = new MenuItem("Es Teh", 5000, "Beverage", 10);
        MenuItem m4 = new MenuItem("Kopi", 8000, "Beverage", 8);
        MenuItem m5 = new MenuItem("Keripik", 7000, "Snack", 6);
        MenuItem m6 = new MenuItem("Coklat", 9000, "Snack", 4);

        canteen.addMenu(m1);
        canteen.addMenu(m2);
        canteen.addMenu(m3);
        canteen.addMenu(m4);
        canteen.addMenu(m5);
        canteen.addMenu(m6);

        // 3. Create Customers
        Customer c1 = new Customer("Andi", "10202201", 50000);
        Customer c2 = new Customer("Budi", "10202202");

        c2.topUpBalance(10000);

        // 4. Display Menu
        canteen.displayAvailableMenu();
        canteen.displayMenuByCategory("Food");

        // 5. Search Menu
        MenuItem found = canteen.searchMenuByName("Kopi");
        if (found != null) {
            System.out.println("Found menu:");
            found.displayInfo();
        }

        // 6. Orders
        Order o1 = canteen.createOrder("ORD-001", c1);
        o1.addItem(m1);
        o1.addItem(m3);
        canteen.completeOrder(o1);

        Order o2 = canteen.createOrder("ORD-002", c2);
        o2.addItem(m2);
        o2.addItem(m4);
        canteen.completeOrder(o2);

        Order o3 = canteen.createOrder("ORD-003", c1);
        o3.addItem(m5);
        o3.cancelOrder();

        // Display Orders
        o1.displayOrder();
        o2.displayOrder();
        o3.displayOrder();

        // 7. Summary
        canteen.displaySummary();
        c1.displayInfo();
        c2.displayInfo();
    }
}