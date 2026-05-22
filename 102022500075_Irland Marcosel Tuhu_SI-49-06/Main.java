public class Main {
    public static void main(String[] args) {
        Kantin kantinIrland = new Kantin("GarudaEats Irland");

        
        kantinIrland.tambahMenu(new MenuItem("Nasi Goreng", 15000, "Makanan", 10));
        kantinIrland.tambahMenu(new MenuItem("Mie Ayam", 12000, "Makanan", 5));
        kantinIrland.tambahMenu(new MenuItem("Es Teh", 5000, "Minuman", 20));
        kantinIrland.tambahMenu(new MenuItem("Jus Jeruk", 8000, "Minuman", 10));
        kantinIrland.tambahMenu(new MenuItem("Keripik", 3000, "Snack"));
        kantinIrland.tambahMenu(new MenuItem("Gorengan", 2000, "Snack", 50));
        
        
        MenuItem keripik = kantinIrland.cariMenuByNama("Keripik");
        if(keripik != null) keripik.tambahStok(15);

        
        Customer customer1 = new Customer("Irland Marcosel", "102022500075", 50000);
        Customer customer2 = new Customer("Adik Irland", "102022500075"); 
        customer2.topUpSaldo(10000);

        
        kantinIrland.tampilkanMenuTersedia();
        kantinIrland.tampilkanMenuByKategori("Makanan");

        
        System.out.println("\nMencari menu 'Mie Ayam'...");
        MenuItem cari = kantinIrland.cariMenuByNama("Mie Ayam");
        if(cari != null) cari.displayInfo();

        Order order1 = kantinIrland.buatOrder("ORD-001", customer1);
        order1.tambahItem(kantinIrland.cariMenuByNama("Nasi Goreng"));
        order1.tambahItem(kantinIrland.cariMenuByNama("Es Teh"));
        kantinIrland.selesaikanOrder(order1);
        order1.displayOrder();

        Order order2 = kantinIrland.buatOrder("ORD-002", customer2);
        order2.tambahItem(kantinIrland.cariMenuByNama("Nasi Goreng")); 
        kantinIrland.selesaikanOrder(order2);
        order2.displayOrder();

        Order order3 = kantinIrland.buatOrder("ORD-003", customer1);
        order3.tambahItem(kantinIrland.cariMenuByNama("Jus Jeruk"));
        order3.batalkanOrder();
        order3.displayOrder();

        kantinIrland.tampilkanRekap();
        customer1.displayInfo();
        customer2.displayInfo();
    }
}