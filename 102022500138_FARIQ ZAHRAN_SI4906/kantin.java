public class kantin {
    private static final int kapasitasMenu = 50;
    private String namaKantin;
    private MenuItem[]daftarMenu;
    private int jumlahMenu;
    private int totalOrderSelesai;
public kantin(String namaKantin) {
    this.namaKantin = namaKantin;
    this.daftarMenu = new MenuItem[kapasitasMenu];
    this.jumlahMenu = 0;
    this.totalOrderSelesai = 0;
 }
public String getNamaKantin() {
    return namaKantin;
}
public int getTotalOrderSelesai() {
    return totalOrderSelesai;
}
public void tambahMenu(MenuItem item) {
    if(jumlahMenu < kapasitasMenu) {
        daftarMenu[jumlahMenu] =item;
        jumlahMenu++;
    }else {
        System.out.println("mencapai kapasitas maksimal");
    }
}
public void tampilkanMenuTersedia() {
    for(int i= 0; i < jumlahMenu ; i++){
        if(daftarMenu[i]. isAvailable()){
            daftarMenu[i].displayInfo();
        }
    }

    }
public void tampilkanMenuByKategori(String Kategori) {
    for(int i = 0; i < jumlahMenu; i++) {
        if(daftarMenu[i].getKategori().equalsIgnoreCase(Kategori)){
            daftarMenu[i].displayInfo();
        }
    }
}
public MenuItem cariMenuByNama(String nama) {
    for(int i = 0; i < jumlahMenu; i++){
        if(daftarMenu[i].getNama().equalsIgnoreCase(nama)) {
            daftarMenu[i].getNama();
            return daftarMenu[i];                   
        }
    }
     return null;
}
public Order buatOrder(String orderId, Customer customer) {
    return new Order(orderId, customer);       
    }
    
public void selesaikanOrder(Order order) {
    if(order.prosesOrder()) {
        totalOrderSelesai++;
        System.out.println("order selesai");
    }else {
        System.err.println("order gagal");
    }
}
public void tampilkanRekap() {
System.err.println("----------rekap kantin---------");
System.err.println("kantin " + namaKantin);
System.err.println("Menu: " + jumlahMenu);
System.err.println("Total: " + totalOrderSelesai);
}
}


