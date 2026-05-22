public class Customer {
    private String nama;
    private String nim;
    private double saldo;
    private int poin;
public Customer(String nama, String nim){
    this.nama = nama;
    this.nim = nim;
    this.saldo = 0;
    this.poin= 0;
}
public Customer(String nama, String nim, double saldoAwal){
    this.nama = nama;
    this.nim = nim;
    this.saldo = saldoAwal;
    this.poin = 0;
    }
public String getNama() {
    return nama;
}
public String getNim() {
    return nim;
}
public double getSaldo() {
    return saldo;
}
public int getPoin() {
    return poin;
}
public void topUpSaldo(double jumlah){
    if(jumlah > 0){
        saldo += jumlah;
    }else {
        System.out.println("Topup gagal");
    }
}
public boolean bayar(double jumlah){
    if(saldo >= jumlah) {
        saldo -= jumlah;
        return true;
    }else {
        System.out.println("saldo tidak cukup");
        return false;
    }
}
public void tambahPoin (int poin) {
    this.poin += poin;
}
public void  displayInfo(){
    System.out.println("NIM: " + nim + " " + "nama: " + nama + " " + "saldo: " + saldo + " " + "poin: " + poin);
    
}
@Override
    public String toString() {
        return nama + " (" + nim + ")";
    }
}

