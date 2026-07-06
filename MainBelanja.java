import belanjaan.*;
import java.util.ArrayList;

public class MainBelanja {
    public static void main(String[] args) {
        ArrayList<BarangBelanja> keranjang = new ArrayList<>();

        Makanan roti = new Makanan("M001", "Roti Tawar", 15000);
        ItemBelanja<String> sabun = new ItemBelanja<>("B001", "Sabun Mandi", 5000, "Kebutuhan Rumah");

        keranjang.add(roti);
        keranjang.add(sabun);

        System.out.println("=== Keranjang Belanja ===");
        int total = 0;
        for(BarangBelanja b : keranjang) {
            b.info();
            total += b.getHarga();
        }

        System.out.println("\nTotal Harga: Rp" + total);
        System.out.println("Harga Sabun setelah diskon: Rp" + sabun.hitungDiskon(sabun.getHarga()));
    }
}
