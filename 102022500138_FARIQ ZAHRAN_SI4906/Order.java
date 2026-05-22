public class Order {
    private static final int kapasitasItem = 10;
    private String orderId;
    private Customer customer;
    private MenuItem[] items;
    private int jumlahItem;
    private String status;
public Order(String orderId, Customer customer) {
    this.orderId = orderId;
    this.customer = customer;
    this.items = new MenuItem[kapasitasItem];
    this.status = "menunggu";
    this.jumlahItem = 0;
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
public int getJumlahItem() {
    return jumlahItem;
}
public boolean tambahItem (MenuItem item) {
    if (!status.equalsIgnoreCase("MENUNGGU")) {
         System.out.println("Tidak bisa tambah item, order tidak dalam status MENUNGGU");
         return false;
    }
    if (jumlahItem >= kapasitasItem) {
        System.out.println("Order sudah penuh!");
        return false;
     }
    if (!item.isAvailable()) {
        System.out.println("Stok habis!");
         return false;
    }
    items[jumlahItem] = item;
    jumlahItem++;
    return true;
   
}
public double hitungTotal() {
    double total = 0;
    for(int i = 0; i < jumlahItem; i++) {
        total += items[i].getHarga();
    }
      return total;
}
public boolean prosesOrder() {
    if (!status.equalsIgnoreCase("MENUNGGU")) {
            System.out.println("Order tidak bisa diproses");
            return false;
        }
        double total = hitungTotal();
        
        if (!customer.bayar(total)) {
            status = "DIBATALKAN";
            return false;
        }
        for (int i = 0; i < jumlahItem; i++) {
            items[i].kurangiStok();
        }
        customer.tambahPoin(jumlahItem);
        status = "SELESAI";
        return true;
 
}
public void batalkanOrder(){
  if (status.equalsIgnoreCase("SELESAI")) {
            System.out.println("Order sudah selesai, tidak bisa dibatalkan");
        } else {
         status = "DIBATALKAN";
        }
}
public void displayOrder(){
  System.out.println("=== Detail Order ===");
        System.out.println("Order ID: " + orderId);
        System.out.println("Customer: " + customer); // pakai toString()

        System.out.println("Item:");
        for (int i = 0; i < jumlahItem; i++) {
            System.out.println("- " + items[i].getNama() + " (" + items[i].getHarga() + ")");
        }

        System.out.println("Total: " + hitungTotal());
        System.out.println("Status: " + status);
}
}
