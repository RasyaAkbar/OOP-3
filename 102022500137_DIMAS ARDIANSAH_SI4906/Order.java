public class Order{
    private String orderId;
    private Customer customer;
    private MenuItem[] items;
    private int jumlahItem;
    private String status;

    public Order(String orderId, Customer customer){
        this.orderId = orderId;
        this.customer = customer;
        this.items = new MenuItem[10];
        this.jumlahItem = 0;
        this.status = "MENUNGGU";
    
    }
        public String getOrderId(){
        return orderId;
    }
        public Customer getCustomer(){
        return customer;
    }
        public String getStatus(){
        return status;
    }
        public int getJumlahItem(){
         return jumlahItem;
    }
        public boolean tambahItem(MenuItem item){
            if (!this.status.equals("MENUNGGU")){
                System.out.println("Gagal: Pesanan sudah " + this.status);
                return false;
            }
            if (jumlahItem >= 10){
                System.out.println ("Gagal: Jumlah item sudah mencapai batas maksimum.");
                return false;
            }
            if (!item.isAvailable()){
                System.out.println("Gagal: " + item.getNama() + " tidak tersedia.");
                return false;
            }
            this.items[jumlahItem] = item;
            jumlahItem++;
            return true;
        }
    public double hitungTotal(){
        double total = 0;
        for (int i = 0; i < jumlahItem; i++){
            total += this.items[i].getHarga();
        }
        return total;
    }
    public boolean prosesOrder(){
        if (!this.status.equals("MENUNGGU")){
            System.out.println("Gagal: Pesanan sudah" + this.status);
            return false;
        }
        double totalHarga = hitungTotal();
        boolean pembayaranBerhasil = customer.bayar(totalHarga);

        if (pembayaranBerhasil){
            for (int i = 0; i < jumlahItem; i++){
                this.items[i].kurangiStok();
                this.customer.tambahPoin(1);
            }
            this.status = "SELESAI";
            return true;
        }
        return false;
    }
    public void batalkanOrder(){
        if (this.status.equals("SELESAI")){
            System.out.println ("Pesanan sudah diproses");
    }else{
        this.status = "DIBATALKAN";
        System.out.println("Pesanan" + this.orderId + " DIBATALKAN.");
         }
    }
    public void displayOrder(){
        System.out.println ("Order ID:" + this.orderId);
        System.out.println ("Customer:" + this.customer.getNama());
        System.out.println ("Status:" + this.status);
        for (int i = 0; i < jumlahItem; i++){
            System.out.println("- " + this.items[i].getNama() + " (Rp" + this.items[i].getHarga() + ")");
        }
        System.out.println("Total Harga: Rp" + hitungTotal());
    }
}
