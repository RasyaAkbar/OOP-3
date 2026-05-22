public class Order {
    private String orderId;
    private Customer customer;
    private MenuItem[] items;
    private int jumlahItem;
    private String status;

    public Order(String orderId, Customer customer) {
        this.orderId = orderId;
        this.customer = customer;
        this.items = new MenuItem[10]; 
        this.jumlahItem = 0;
        this.status = "MENUNGGU";
    }

    public String getOrderId() { return orderId; }
    public String getStatus() { return status; }

    public boolean tambahItem(MenuItem item) {
        if (jumlahItem < 10 && item.isAvailable() && status.equals("MENUNGGU")) {
            items[jumlahItem] = item;
            jumlahItem++;
            return true;
        }
        System.out.println("Gagal tambah item: Pesanan penuh, stok habis, atau status bukan MENUNGGU.");
        return false;
    }

    public double hitungTotal() {
        double total = 0;
        for (int i = 0; i < jumlahItem; i++) {
            total += items[i].getHarga();
        }
        return total;
    }

    public boolean prosesOrder() {
        double total = hitungTotal();
        if (customer.bayar(total)) {
            for (int i = 0; i < jumlahItem; i++) {
                items[i].kurangiStok();
                customer.tambahPoin(1);
            }
            this.status = "SELESAI";
            return true;
        }
        return false;
    }

    public void batalkanOrder() {
        if (!status.equals("SELESAI")) {
            this.status = "DIBATALKAN";
        } else {
            System.out.println("Pesanan sudah selesai, tidak bisa dibatalkan.");
        }
    }

    public void displayOrder() {
        System.out.println("\nOrder ID: " + orderId + " | Customer: " + customer.getNama());
        for (int i = 0; i < jumlahItem; i++) {
            System.out.println("- " + items[i].getNama() + ": Rp" + items[i].getHarga());
        }
        System.out.println("Total: Rp" + hitungTotal() + " | Status: " + status);
    }
}