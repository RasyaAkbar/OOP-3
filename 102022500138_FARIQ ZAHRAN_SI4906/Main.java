public class Main {
    public static void main(String[] args) {
        kantin kantin = new kantin("GarudaEats");
        System.err.println("");
        System.out.println("==========DAFTAR MENU KANTIN==========");
        MenuItem m1 = new MenuItem("Nasi Goreng", 15000, "Makanan", 5);
        MenuItem m2 = new MenuItem("Mie Goreng",10000, "Makanan", 5);
        MenuItem m3 = new MenuItem("Es Teh", 5000, "Minuman", 5);
        MenuItem m4 = new MenuItem("Lemon Tea", 6000, "Minuman", 5);
        MenuItem m5 = new MenuItem("Bakwan", 2000, "Snack", 5);
        MenuItem m6 = new MenuItem("Tempe Goreng", 2000, "Snack", 5);

        kantin.tambahMenu(m1);
        kantin.tambahMenu(m2);
        kantin.tambahMenu(m3);
        kantin.tambahMenu(m4);
        kantin.tambahMenu(m5);
        kantin.tambahMenu(m6);
          

        Customer C1 = new Customer("Andre", "102022500138");
        Customer C2 = new Customer("Andi", "102022400139", 20000);
        Customer C3 = new Customer("Fariq", "102022300149", 1000000);

        kantin.tampilkanMenuTersedia();
        kantin.tampilkanMenuByKategori("Makanan");

        System.out.println("   ");
        System.out.println("======Menu yang dicari======");

        MenuItem cari = kantin.cariMenuByNama("Nasi Goreng");
        if(cari != null) {
            cari.displayInfo();
        }else {
            System.err.println("Tidak ada ");
        }
        System.out.println("");

        Order o1 = kantin.buatOrder("A1", C1);
        o1.tambahItem(m1);
        o1.tambahItem(m4);
        o1.tambahItem(m5);
        o1.batalkanOrder();
        o1.displayOrder();
        
      

        Order o2 = kantin.buatOrder("A2", C2);
        o2.tambahItem(m2);
        o2.tambahItem(m1);
        o2.tambahItem(m4);
        kantin.selesaikanOrder(o2);
        o2.displayOrder();
        

        Order o3 = kantin.buatOrder("A3", C3);
        o3.tambahItem(m1);
        o3.tambahItem(m2);
        o3.tambahItem(m3);
        o3.tambahItem(m4);
        o3.tambahItem(m5);
        o3.tambahItem(m6);
        kantin.selesaikanOrder(o3);
        o3.displayOrder();
       

        kantin.tampilkanRekap();
        C1.displayInfo();
        C2.displayInfo();
        C3.displayInfo();
        
        








    }

}
