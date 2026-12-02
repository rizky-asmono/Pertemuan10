public class UcapanSalam {
 
    static void cetakGaris(char simbol, int panjang) {
        for (int i = 0; i < panjang; i++) {
            System.out.print(simbol);
        }
        System.out.println();
    }
 
    static void salam(String nama, int jam) {
        String waktu;
        if (jam < 11) {
            waktu = "pagi";
        } else if (jam < 15) {
            waktu = "siang";
        } else if (jam < 18) {
            waktu = "sore";
        } else {
            waktu = "malam";
        }
        System.out.println("Selamat " + waktu + ", " + nama + "!");
    }
 
    public static void main(String[] args) {
        cetakGaris('*', 25);
        salam("Dimas", 8);
        salam("Nadia", 13);
        salam("Raka", 20);
        salam("Budi", 16);
        cetakGaris('~', 10);
        
    }
}

