public class NilaiTerbesar {
 
    static int maks(int a, int b) {
        System.out.print("[maks int,int] ");
        return (a > b) ? a : b;
    }
 
    static int maks(int a, int b, int c) {
        System.out.print("[maks int,int,int] ");
        return maks(maks(a, b), c);
    }
 
    static double maks(double a, double b) {
        System.out.print("[maks double,double] ");
        return (a > b) ? a : b;
    }
 
    static int maks(int[] data) {
        System.out.print("[maks array] ");
        int hasil = data[0];
        for (int x : data) {
            if (x > hasil) hasil = x;
        }
        return hasil;
    }

    static double maks(double[] data) {
        System.out.print("[maks double array] ");
        double hasil = data[0];
        for (double x : data) {
            if (x > hasil) hasil = x;
        }
        return hasil;
    }
 
    public static void main(String[] args) {
        System.out.println(maks(7, 12));
        System.out.println(maks(7, 12, 9));
        System.out.println(maks(3.5, 2.75));
        System.out.println(maks(new int[]{4, 18, 6, 11}));
        System.out.println(maks(5, 2.5));
        System.out.println(maks(new double[]{2.5, 9.75, 4.0}));
    }
}
