public class UjiRekursi {
    static long jumlahPanggil = 0;      // variabel milik class
 
    // a^n dengan rekursi biasa
    static long pangkat(int a, int n) {
        jumlahPanggil++;
        if (n == 0) {
            return 1;                    // base case
        }
        return a * pangkat(a, n - 1);
    }
 
    // bilangan Fibonacci ke-n dengan rekursi ganda
    static long fib(int n) {
        jumlahPanggil++;
        if (n <= 1) {
            return n;                    // base case
        }
        return fib(n - 1) + fib(n - 2);
    }
 
    public static void main(String[] args) {
        int[] uji = {5, 10, 20, 30};
        for (int n : uji) {
            jumlahPanggil = 0;
            long p = pangkat(2, n);
            long panggilPangkat = jumlahPanggil;
 
            jumlahPanggil = 0;
            long f = fib(n);
            System.out.println("n=" + n + " | 2^n=" + p + " ("
                    + panggilPangkat + " panggilan) | fib=" + f
                    + " (" + jumlahPanggil + " panggilan)");
        }
    }
}
