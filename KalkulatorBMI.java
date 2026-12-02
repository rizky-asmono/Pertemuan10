import java.util.Scanner;

public class KalkulatorBMI {

    static double hitungBMI(double beratKg, double tinggiCm) {
        double tinggiMeter = tinggiCm / 100.0;
        return beratKg / (tinggiMeter * tinggiMeter);
    }

    static String kategoriBMI(double bmi) {
        if (bmi < 18.5) {
            return "Kurus";
        } else if (bmi < 25.0) {
            return "Normal";
        } else if (bmi < 30.0) {
            return "Gemuk";
        }
        return "Obesitas";
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Masukkan berat badan (kg): ");
        double berat = scanner.nextDouble();

        System.out.print("Masukkan tinggi badan (cm): ");
        double tinggi = scanner.nextDouble();

        double bmi = hitungBMI(berat, tinggi);
        String kategori = kategoriBMI(bmi);

        System.out.printf("BMI      : %.2f%n", bmi);
        System.out.println("Kategori : " + kategori);

        scanner.close();
    }
}