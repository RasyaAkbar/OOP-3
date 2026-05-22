public class Kantin {
    private String namaKantin;
    private MenuItem[] daftarMenu;
    private int jumlahMenu;
    private int totalOrderSelesai;

    public Kantin (String namaKantin){
        this.namaKantin = namaKantin;
        this.daftarMenu = new MenuItem[50];
        this.jumlahMenu = 0;
        this.totalOrderSelesai = 0;
}  
    public String getNamaKantin(){
        return namaKantin;
    }
    public int getTotalOrderSelesai(){
        return totalOrderSelesai;
    }
    public void tambahMenu(MenuItem item){
        if (jumlahMenu < 50){
            this.daftarMenu[jumlahMenu] = item;
            jumlahMenu++;
        }else {
            System.out.println ("Gagal: Daftar Menu Penuh.");
        }
    }
    public void tampilkanMenuTersedia(){
        System.out.println("Menu  tersedia di" + this.namaKantin + "==");
        boolean addMenu = false;

        for (int i = 0; i < jumlahMenu; i++){
            if (this.daftarMenu[i].isAvailable()){
                System.out.println (" -" + this.daftarMenu[i].getNama() + " [ " + this.daftarMenu[i].getKategori () + " ] : Rp" + this.daftarMenu[i].getHarga());
                addMenu = true;
            }
        }
        if (!addMenu){
            System.out.println("Maaf, tidak ada menu yang tersedia saat ini.");
        }   
    }
    public void tampilkanMenuByKategori(String kategori){
        System.out.println ("Menu" + kategori + "di" + this.namaKantin + "==");
        boolean addMenu = false;

        for (int i = 0; i < jumlahMenu; i++){
            if (this.daftarMenu[i].getKategori().equalsIgnoreCase(kategori)){
                System.out.println ("-" + this.daftarMenu[i].getNama() + " : Rp" + this.daftarMenu[i].getHarga());
                addMenu = true;
            }
        }
        if (!addMenu){
            System.out.println ("Maaf, tidak ada menu dengan kategori" + kategori + "saat ini.");
        }
    }
    public MenuItem cariMenuByNama(String nama){
        for (int i = 0; i < jumlahMenu; i ++){
            if (this.daftarMenu[i].getNama().equalsIgnoreCase(nama)){
                return this.daftarMenu[i];
            }
        }
        return null;
    }
    public Order buatOrder(String orderId, Customer customer){
        return new Order(orderId, customer);
    }
    public void selesaikanOrder(Order order){
        boolean sukses = order.prosesOrder();
        if (sukses){
            this.totalOrderSelesai++;
            System.out.println("Order" + order.getOrderId() + "Berhasil");
        }else {
            System.out.print("Order" + order.getOrderId() + "Gagal");
        }
    }
    public void tampilkanRekap(){
        System.out.println ("Rekap" + this.namaKantin.toUpperCase() + "==");

        int menuTersedia = 0;
        for (int i = 0; i < jumlahMenu; i++){
            if (this.daftarMenu[i].isAvailable()){
                menuTersedia++;
            }
        }
        System.out.println ("Total Menu Terdaftar: " + this.jumlahMenu);
        System.out.println (" Total Menu Tersedia: " + menuTersedia);  
        System.out.println ("Total Order:" + this.totalOrderSelesai);
        System.out.println ("===");
    }

}

