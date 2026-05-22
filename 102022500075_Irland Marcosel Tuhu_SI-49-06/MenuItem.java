public class MenuItem {
    private final String nama;
    private double harga;
    private final String kategori;
    private int stok;

    public MenuItem(String nama, double harga, String kategori) {
        this.nama = nama;
        this.harga = harga;
        this.kategori = kategori;
        this.stok = 0;
    }

    public MenuItem(String nama, double harga, String kategori, int stok) {
        this.nama = nama;
        this.harga = harga;
        this.kategori = kategori;
        this.stok = stok;
    }

    public String getNama() { return nama; }
    public double getHarga() { return harga; }
    public String getKategori() { return kategori; }
    public int getStok() { return stok; }

    public void setHarga(double hargaBaru) { this.harga = hargaBaru; }

    public void tambahStok(int jumlah) { this.stok += jumlah; }

    public boolean kurangiStok() {
        if (this.stok > 0) {
            this.stok--;
            return true;
        }
        return false;
    }

    public boolean isAvailable() { return this.stok > 0; }

    public void displayInfo() {
        System.out.println(nama + " [" + kategori + "] - Rp" + harga + " (Stok: " + stok + ")");
    }
}