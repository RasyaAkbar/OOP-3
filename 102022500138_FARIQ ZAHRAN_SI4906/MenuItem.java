public class MenuItem {
    private String nama;
    private double harga;
    private String kategori;
    private int stok;
public MenuItem(String nama, double harga, String kategori) {
    this.nama = nama;
    this.harga = harga;
    this.kategori = kategori;
    this.stok = 0;
    }
public MenuItem(String nama, double harga, String kategori,int stok) {
    this.nama = nama;
    this.harga = harga;
    this.kategori = kategori;
    this.stok = stok;
    }
public String getNama() {
    return this.nama;
    }
public double getHarga() {
    return this.harga;
    }
public String getKategori() {
    return this.kategori;
    }
public int getStok() {
    return this.stok;
    }
public void setHarga(double hargaBaru) {
    this.harga = hargaBaru;
    }
public void tambahStok(int jumlah) {
    this.stok += jumlah;
    } 
public boolean kurangiStok() {
    if(stok == 0){
        return false;
    }
    else {
        stok -= 1;
        return true;
    }
        }
public boolean isAvailable() {
    if(stok > 0){
        return true;
    }else {
        return false;
    }
    }
public void displayInfo() {
    System.out.println("kategori: " + kategori +"| " +  "item: " + nama + "| " + "harga: " + harga + "| " +" tersedia: " + stok);
        }   
}
