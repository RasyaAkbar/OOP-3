public class Customer {
    private String nama;
    private String nim;
    private double saldo;
    private int poin;

    public Customer(String nama, String nim) {
        this.nama = nama;
        this.nim = nim;
        this.saldo = 0;
        this.poin = 0;
    }

    public Customer(String nama, String nim, double saldoAwal) {
        this.nama = nama;
        this.nim = nim;
        this.saldo = saldoAwal;
        this.poin = 0;
    }

    public String getNama() { return nama; }
    public String getNim() { return nim; }
    public double getSaldo() { return saldo; }
    public int getPoin() { return poin; }

    public void topUpSaldo(double jumlah) {
        if (jumlah > 0) {
            this.saldo += jumlah;
            System.out.println("Top up berhasil. Saldo saat ini: Rp" + saldo);
        } else {
            System.out.println("Jumlah top up harus lebih dari 0!");
        }
    }

    public boolean bayar(double jumlah) {
        if (this.saldo >= jumlah) {
            this.saldo -= jumlah;
            return true;
        }
        System.out.println("Saldo tidak cukup untuk membayar Rp" + jumlah);
        return false;
    }

    public void tambahPoin(int poin) { this.poin += poin; }

    public void displayInfo() {
        System.out.println("Customer: " + nama + " (" + nim + ") | Saldo: Rp" + saldo + " | Poin: " + poin);
    }
}