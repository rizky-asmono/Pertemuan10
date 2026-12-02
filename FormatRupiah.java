import java.util.Locale;

public class FormatRupiah {

    static String formatRupiah(int nominal) {
        return "Rp " + nominal;
    }

    static String formatRupiah(double nominal) {
        return String.format(Locale.US, "Rp %.2f", nominal);
    }

    static String formatRupiah(int nominal, boolean pakaiSen) {
        if (pakaiSen) {
            return "Rp " + nominal + ",00";
        }
        return formatRupiah(nominal);
    }

    public static void main(String[] args) {
        String hasilInt = formatRupiah(25000);
        String hasilDouble = formatRupiah(25000.50);
        String hasilSenTrue = formatRupiah(25000, true);
        String hasilSenFalse = formatRupiah(25000, false);

        System.out.println(hasilInt);
        System.out.println(hasilDouble);
        System.out.println(hasilSenTrue);
        System.out.println(hasilSenFalse);
    }
}