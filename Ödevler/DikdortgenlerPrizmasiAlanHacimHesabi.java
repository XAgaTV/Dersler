import java.util.Scanner;

public class DikdortgenlerPrizmasiAlanHacimHesabi{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("İlk kenarı giriniz: ");
        double a = input.nextDouble();

        System.out.println("İkinci kenarı giriniz: ");
        double b = input.nextDouble();

        System.out.println("Üçüncü kenarı giriniz: ");
        double c = input.nextDouble();

        double alan = 2 * (a * b + a * c + b * c);
        double hacim = a * b * c;

        System.out.println("Yüzey Alanı: " + alan);
        System.out.println("Hacim: " + hacim);
    }
}
