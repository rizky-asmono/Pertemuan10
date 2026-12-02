public class StrukKopi {
 
    static void cetakGaris() {
        System.out.println("-----------------------------");
    }
  
    public static void main(String[] args) {
        cetakKop();
        System.out.println("Kopi Susu       x2   36000");
        System.out.println("Roti Bakar      x1   18000");
        cetakGaris();
        System.out.println("TOTAL                54000");
        cetakGaris();
        System.out.println("   Terima kasih, sampai jumpa!");
    }
    static void cetakKop() {
        cetakGaris();
        System.out.println("       KEDAI KOPI KITA");
        System.out.println("   Jl. Soekarno Hatta, Malang");
        cetakGaris();
    }
}
