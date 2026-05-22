public class MenuItem {
    private String name;
    private double price;
    private String category;
    private int stock;

    // Constructor 1
    public MenuItem(String name, double price, String category) {
        this.name = name;
        this.price = price;
        this.category = category;
        this.stock = 0;
    }

    // Constructor 2
    public MenuItem(String name, double price, String category, int stock) {
        this.name = name;
        this.price = price;
        this.category = category;
        this.stock = stock;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public String getCategory() {
        return category;
    }

    public int getStock() {
        return stock;
    }

    public void setPrice(double newPrice) {
        this.price = newPrice;
    }

    public void addStock(int amount) {
        if (amount > 0) {
            stock += amount;
        }
    }

    public boolean reduceStock() {
        if (stock > 0) {
            stock--;
            return true;
        }
        return false;
    }

    public boolean isAvailable() {
        return stock > 0;
    }

    public void displayInfo() {
        System.out.println(name + " | Rp" + price + " | " + category + " | Stock: " + stock);
    }
}