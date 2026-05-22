public class MenuItem{
    private String nama;
    private double harga;
    private String kategori;
    private int stok;

    public MenuItem(String nama, double harga, String kategori){
         this.nama = nama;
        this.harga = harga;
        this.kategori = kategori;
        this. stok = 0;
    }
    public MenuItem(String nama, double harga, String kategori, int stok){
         this.nama = nama;
         this.harga = harga;
         this.kategori = kategori;
         this.stok = stok;
    }
    public String getNama(){
         return nama;
    }
    public double getHarga(){
         return harga;
    }
    public String getKategori(){
         return kategori;
    }
    public int getStok(){
         return stok;
    }
    public void setHarga(double harga){
         if (harga >= 0){
        this.harga = harga;
        } else {
        System.out.println("Harga harus tidak negatif.");
         }
    }
    public void tambahStok(int stok){
        if (stok > 0){
        this.stok += stok;
         } else {
        System.out.println("Jumlah penambahan harus lebih dari 0.");
        }
    }
    public boolean kurangiStok(){
    if (this.stok > 0){
        this.stok -= 1;
        return true;
    } else {
        return false;
        }
    }
    public boolean isAvailable(){
    return this.stok > 0;
    }

    public void displayInfo(){
    System.out.println("Nama:" + nama);
    System.out.println("Harga: Rp" + harga);
    System.out.println("Kategori:" + kategori);
    System.out.println("Stok:" + stok);
    }   
}


