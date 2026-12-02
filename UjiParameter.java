import java.util.Arrays;
 
public class UjiParameter {
 
    static int naikkanHarga(int harga) {
        harga = harga + 5000;
        System.out.println("  di dalam method : " + harga);
        return harga;
    }

    
 
    static void naikkanSemua(int[] daftarHarga) {
        for (int i = 0; i < daftarHarga.length; i++) {
            daftarHarga[i] = daftarHarga[i] + 5000;
        }
    }
 
    static int[] hargaDiskon(int[] daftarHarga) {
        int[] hasil = new int[daftarHarga.length];
        for (int i = 0; i < daftarHarga.length; i++) {
            hasil[i] = daftarHarga[i] * 90 / 100;
        }
        return hasil;
    }
 
    public static void main(String[] args) {
        int harga = 20000;
        harga = naikkanHarga(harga);
        System.out.println("harga di main    : " + harga);
 
        int[] menu = {15000, 22000, 30000};
        naikkanSemua(menu);
        System.out.println("menu setelah naik: " + Arrays.toString(menu));
 
        int[] promo = hargaDiskon(menu);
        System.out.println("promo            : " + Arrays.toString(promo));
        System.out.println("menu tetap       : " + Arrays.toString(menu));
    }
}
