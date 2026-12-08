import java.util.Scanner;

public class KoniAlanHacimHesabi{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Yarıçap giriniz: ");
        double r = input.nextDouble();

        System.out.println("Yükseklik giriniz: ");
        double h = input.nextDouble();

        double l = Math.sqrt(Math.pow(r, 2) + Math.pow(h, 2));

        double alan = 3.14 * Math.pow(r, 2) + 3.14 * r * l;
        double hacim = (3.14 * Math.pow(r, 2) * h) / 3;

        System.out.println("Koninin yüzey alanı: " + alan);
        System.out.println("Koninin hacmi: " + hacim);
    }
}
