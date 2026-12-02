import java.util.Scanner;

public class Palindrom {

    static boolean isPalindrom(String s, int kiri, int kanan) {
        if (kiri >= kanan) {
            return true;
        }
        if (s.charAt(kiri) != s.charAt(kanan)) {
            return false;
        }
        return isPalindrom(s, kiri + 1, kanan - 1);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Masukkan kata: ");
        String kata = scanner.nextLine();

        boolean hasil = isPalindrom(kata, 0, kata.length() - 1);

        if (hasil) {
            System.out.println(kata + " adalah palindrom.");
        } else {
            System.out.println(kata + " bukan palindrom.");
        }

        scanner.close();
    }
}
