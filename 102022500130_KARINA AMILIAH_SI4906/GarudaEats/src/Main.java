public class Main {
    public static void main(String[] args) {
        Kantin kantin = new Kantin("GarudaEats");

        MenuItem m1 = new MenuItem("Nasi Goreng", 15000, "Makanan", 5);
        MenuItem m2 = new MenuItem("Mie Ayam", 12000, "Makanan", 5);
        MenuItem m3 = new MenuItem("Es Teh", 5000, "Minuman", 10);
        MenuItem m4 = new MenuItem("Jus Jeruk", 10000, "Minuman", 5);
        MenuItem m5 = new MenuItem("Keripik Tempe", 7000, "Snack", 10);
        MenuItem m6 = new MenuItem("Coklat", 8000, "Snack");

        m6.tambahStok(5);

        kantin.tambahMenu(m1);
        kantin.tambahMenu(m2);
        kantin.tambahMenu(m3);
        kantin.tambahMenu(m4);
        kantin.tambahMenu(m5);
        kantin.tambahMenu(m6);

        Customer c1 = new Customer("Karina", "102022500130", 50000);
        Customer c2 = new Customer("Amiliah", "031005220201");

        c2.topUpSaldo(10000);

        System.out.println("=== MENU TERSEDIA ===");
        kantin.tampilkanMenuTersedia();

        System.out.println("=== MENU MAKANAN ===");
        kantin.tampilkanMenuByKategori("Makanan");

        System.out.println("=== CARI MENU ===");
        MenuItem hasil = kantin.cariMenuByNama("Es Teh");
        if (hasil != null) {
            hasil.displayInfo();
        }

        Order order1 = kantin.buatOrder("ORD-001", c1);
        order1.tambahItem(m1);
        order1.tambahItem(m3);
        kantin.selesaikanOrder(order1);
        order1.displayOrder();

        Order order2 = kantin.buatOrder("ORD-002", c2);
        order2.tambahItem(m1);
        order2.tambahItem(m2);
        order2.tambahItem(m4);
        kantin.selesaikanOrder(order2);
        order2.displayOrder();

        Order order3 = kantin.buatOrder("ORD-003", c1);
        order3.tambahItem(m5);
        order3.batalkanOrder();
        order3.displayOrder();

        System.out.println("=== REKAP ===");
        kantin.tampilkanRekap();

        System.out.println("=== CUSTOMER ===");
        c1.displayInfo();
        c2.displayInfo();
    }
}