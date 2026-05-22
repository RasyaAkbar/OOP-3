public class Main{
    public static void main(String[] args){
        Kantin kantin= new Kantin("Kantin Yummy");

        MenuItem m1 = new MenuItem("Rice Bowl", 20000, "Makanan", 5);
        MenuItem m2 = new MenuItem("Steak", 50000, "Makanan", 5);
        MenuItem m3 = new MenuItem("Matcha", 20000,"Minuman",5);
        MenuItem m4 = new MenuItem("Kopi", 15000, "Minuman",5);
        MenuItem m5 = new MenuItem("Pisang Goreng", 10000, "Snack",5);
        MenuItem m6 = new MenuItem("Kue",10000, "Snack",5);

        kantin.tambahMenu(m1);
        kantin.tambahMenu(m2);
        kantin.tambahMenu(m3);
        kantin.tambahMenu(m4);
        kantin.tambahMenu(m5);
        kantin.tambahMenu(m6);

        kantin.tampilkanMenuTersedia();

        Customer c1= new Customer("Nadkuy", "123123123");
        Customer c2= new Customer("Nandul", "456456456");

        c1.topUpSaldo(600000);
        c2.topUpSaldo(15000);
    

        Order o1= kantin.buatOrder("ORD-1", c1);
        o1.tambahItem(m1);
        o1.tambahItem(m3);
        kantin.selesaikanOrder(o1);

        Order o2= kantin.buatOrder("ORD-2", c2);
        o2.tambahItem(m2);
        o2.tambahItem(m6);
        kantin.selesaikanOrder(o2);

        Order o3= kantin.buatOrder("ORD-3", c1);
        o3.tambahItem(m2);
        o3.batalkanOrder();

        kantin.tampilkanRekap();
        c1.displayInfo();
        c2.displayInfo();
    }
}
