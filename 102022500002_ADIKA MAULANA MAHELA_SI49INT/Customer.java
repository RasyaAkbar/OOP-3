public class Customer {
    private String name;
    private String studentId;
    private double balance;
    private int points;

    // Constructor 1
    public Customer(String name, String studentId) {
        this.name = name;
        this.studentId = studentId;
        this.balance = 0;
        this.points = 0;
    }

    // Constructor 2
    public Customer(String name, String studentId, double initialBalance) {
        this.name = name;
        this.studentId = studentId;
        this.balance = initialBalance;
        this.points = 0;
    }

    public String getName() {
        return name;
    }

    public String getStudentId() {
        return studentId;
    }

    public double getBalance() {
        return balance;
    }

    public int getPoints() {
        return points;
    }

    public void topUpBalance(double amount) {
        if (amount > 0) {
            balance += amount;
        } else {
            System.out.println("Invalid top up amount!");
        }
    }

    public boolean pay(double amount) {
        if (balance >= amount) {
            balance -= amount;
            return true;
        } else {
            System.out.println("Insufficient balance!");
            return false;
        }
    }

    public void addPoints(int pts) {
        points += pts;
    }

    public void displayInfo() {
        System.out.println("Customer: " + name);
        System.out.println("ID: " + studentId);
        System.out.println("Balance: Rp" + balance);
        System.out.println("Points: " + points);
    }
}