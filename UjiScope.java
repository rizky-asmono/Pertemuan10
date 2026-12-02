public class UjiScope {
 
    static int hitungBonus(int gaji) {
        int bonus = gaji / 10;          // variabel lokal hitungBonus
        return bonus;
    }
 
    public static void main(String[] args) {
        int gaji = 5000000;              // variabel lokal main
        int total = gaji + hitungBonus(gaji);
        System.out.println("Total diterima: " + total);
        
        String status = "Sesuai target";
        if (total > 5000000) {
            status = "Melebihi target";
           
        }
        System.out.println("Status: " + status);

        for (int bulan = 1; bulan <= 3; bulan++) {
            int akumulasi = total * bulan;
            System.out.println("Bulan " + bulan + ": " + akumulasi);
        }
    }
}
