public class Main {
    public static void main(String[] args ) {
        
        Kantin kantin = new Kantin("Kantin Nadiyas");

        MenuItem m1 = new MenuItem("Nasi Goreng", 20000, "Makanan", 10);
        MenuItem m2 = new MenuItem("Bakmie", 15000, "Makanan", 5);
        MenuItem m3 = new MenuItem("Roasted Milk Tea", 20000, "Minuman", 10);
        MenuItem m4 = new MenuItem("Thai Tea", 15000, "Minuman", 20);
        MenuItem m5 = new MenuItem("fish and Chips", 15000, "Snack", 5);
        MenuItem m6 = new MenuItem("Coklat", 15000, "Snack", 5);

        m6.tambahStok(5);

        kantin.tambahMenu(m1);
        kantin.tambahMenu(m2);
        kantin.tambahMenu(m3);
        kantin.tambahMenu(m4);
        kantin.tambahMenu(m5);

        Customer c1 = new Customer("Widiyut", "1020225", 50000);
        Customer c2 = new Customer("Ndul", "1020226", 20000);

        c1.topUpSaldo(70000);

        kantin.tampilkanMenuTersedia();
        kantin.tampilkanMenuByKategori("Makanan");

        MenuItem cari = kantin.cariMenuByNama("Coffe");
        if (cari != null) {
            cari.displayInfo();
        }

        Order o1 = kantin.buatOrder("ORD-1", c1);
        o1.tambahItem(m1);
        o1.tambahItem(m3);
        kantin.selesaikanOrder(o1);

        Order o2 = kantin.buatOrder("ORD-2", c2);
        o2.tambahItem(m1);
        o2.tambahItem(m1);
        o2.tambahItem(m1);
        kantin.selesaikanOrder(o2);

        Order o3 = kantin.buatOrder("ORD-3", c1);
        o3.tambahItem(m2);
        o3.batalkanOrder();

        kantin.tampilkanRekap();

        c1.displayInfo();
        c2.displayInfo();
    }
}
