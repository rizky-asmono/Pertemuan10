import java.util.Scanner;

public class ValidasiPassword {

    static boolean cukupPanjang(String p) {
        return p != null && p.length() >= 8;
    }

    static boolean adaAngka(String p) {
        if (p == null) {
            return false;
        }
        for (int i = 0; i < p.length(); i++) {
            if (Character.isDigit(p.charAt(i))) {
                return true;
            }
        }
        return false;
    }

    static boolean adaHurufBesar(String p) {
        if (p == null) {
            return false;
        }
        for (int i = 0; i < p.length(); i++) {
            if (Character.isUpperCase(p.charAt(i))) {
                return true;
            }
        }
        return false;
    }

    static boolean isValid(String p) {
        return cukupPanjang(p) && adaAngka(p) && adaHurufBesar(p);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String password;

        do {
            System.out.print("Masukkan password: ");
            password = scanner.nextLine();
            if (!isValid(password)) {
                System.out.println("Password tidak valid (minimal 8 karakter, ada angka, dan ada huruf besar).");
            }
        } while (!isValid(password));

        System.out.println("Password valid dan diterima.");
        scanner.close();
    }
}