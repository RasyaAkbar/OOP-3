public class Customer{
    private String nama;
    private String nim;
    private double saldo;
    private int poin;

    public Customer(String nama, String nim){
        this.nama = nama;
        this.nim = nim;
        this.saldo = 0;
        this.poin = 0;
    }
    public Customer(String nama, String nim, double saldo){
        this.nama = nama;
        this.nim = nim;
        this.saldo = saldo;
        this.poin = 0;
    }
    public String getNama(){
        return nama;
    }
    public String getNim(){
        return nim;
    }
    public double getSaldo(){
        return saldo;
    }
    public int getPoin(){
        return poin;
    }
    public void topUpSaldo (double jumlah){
        if (jumlah <= 0){
            System.out.println("Jumlah top up tidak valid.");
        } else {
            this.saldo += jumlah;
        }
    }
    public boolean bayar(double jumlah){
        if (saldo >= jumlah){
            this.saldo -= jumlah;
            return true;
        } else {
            System.out.println ("Saldo Tidak Cukup.");
            return false;
        }
    }
    public void tambahPoin(int poin){
        this.poin += poin;
    }
    public void displayInfo(){
        System.out.println("Nama:" + nama);
        System.out.println("NIM:" + nim);
        System.out.println("Saldo: Rp" + saldo);
        System.out.println("Poin:" + poin);
    }
}
