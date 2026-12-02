public class TagihanListrik {
 
    static int hitungPemakaian(int meterAwal, int meterAkhir) {
        return meterAkhir - meterAwal;
    }
 
    static double hitungBiaya(int kwh) {
        if (kwh <= 100) {
            return kwh * 1000.0;
        } else {
            return 100 * 1000.0 + (kwh - 100) * 1500.0;
        }
    }
    static double hitungPajak(double biaya) {
        return biaya * 0.10;
    }
 
    static boolean isBoros(int kwh) {
        return kwh > 200;
    }
 
    static String kategori(int kwh) {
        if (kwh <= 100) {
            return "Hemat";
        } else if (kwh <= 200) {
            return "Normal";
        }
        return "Boros";
    }
 
    public static void main(String[] args) {
        int kwh = hitungPemakaian(4520, 4755);
        double biaya = hitungBiaya(kwh);
        double pajak = hitungPajak(biaya);
        double totalTagihan = biaya + pajak;
 
        System.out.println("Pemakaian : " + kwh + " kWh");
        System.out.println("Biaya     : Rp " + biaya);
        System.out.println("Pajak (10%)   : Rp " + pajak);
        System.out.println("Total Tagihan : Rp " + totalTagihan);
        System.out.println("Kategori  : " + kategori(kwh));
        if (isBoros(kwh)) {
            System.out.println("Saran     : kurangi pemakaian AC dan lampu");
        }
        System.out.println("Biaya 80 kWh : Rp " + hitungBiaya(80));
    }
}
