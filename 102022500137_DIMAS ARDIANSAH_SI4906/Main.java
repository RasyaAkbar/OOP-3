public class Main {
    public static void main(String[] args) {
        Kantin kantinAbadi = new Kantin("Kantin Rasakan Abadi");
       
        MenuItem gudeg = new MenuItem ("Gudeg", 15000, "Makanan", 15);
        MenuItem nasiLiwet = new MenuItem ("Nasi Liwet", 12000, "Makanan", 10);
        MenuItem cendol = new MenuItem ("Cendol", 8000, "Minuman", 20);

        MenuItem esDawet = new MenuItem ("Es Dawet", 8000, "Minuman" );
        esDawet.tambahStok(30);

        MenuItem klepon = new MenuItem ("Klepon", 5000, "Snack");
        klepon.tambahStok(40);
        MenuItem lumpiaSemarang = new MenuItem ("Lumpia Semarang", 12000, "Snack");
        lumpiaSemarang.tambahStok(25);

        kantinAbadi.tambahMenu(gudeg);
        kantinAbadi.tambahMenu(nasiLiwet);
        kantinAbadi.tambahMenu(cendol);
        kantinAbadi.tambahMenu(esDawet);
        kantinAbadi.tambahMenu(klepon);
        kantinAbadi.tambahMenu(lumpiaSemarang);

        Customer nazhara = new Customer ("Nazhara", "102033100278");
        nazhara.topUpSaldo(50000);
        Customer rofif = new Customer ("Rofif", "102022500178", 15000);

        System.out.println("=====Kantin Rasakan Abadi=====");

        kantinAbadi.tampilkanMenuTersedia();
        kantinAbadi.tampilkanMenuByKategori("Snack");

        System.out.println ("\n=====Pencarian Menu=====");
        MenuItem hasilCari = kantinAbadi.cariMenuByNama("Gudeg");
        if (hasilCari != null)
            System.out.println("Menu ditemukan:" + hasilCari.getNama() + " - Stok: " + hasilCari.getStok());

        System.out.println("\n=====Order=====");
        Order order1 = new Order("ORD-001", nazhara);
        order1.tambahItem(gudeg);
        order1.tambahItem(cendol);
        order1.displayOrder();
        kantinAbadi.selesaikanOrder(order1);

        Order order2 = new Order("ORD-002", rofif);
        order2.tambahItem(nasiLiwet);
        order2.tambahItem(esDawet);
        order2.displayOrder();
        kantinAbadi.selesaikanOrder(order2);

        Order order3= new Order("ORD-003", nazhara);
        order3.tambahItem(klepon);
        order3.tambahItem(lumpiaSemarang);
        order3.batalkanOrder();
        order3.displayOrder();
        kantinAbadi.selesaikanOrder(order3);

        kantinAbadi.tampilkanRekap();

        System.out.println ("\n=====Info Customer Akhir=====");
        nazhara.displayInfo();
        System.out.println();
        rofif.displayInfo();
        }
 }
