import java.util.Scanner;

public class SilindirAlanHacimHesabi{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Yarıçap giriniz: ");
        double r = input.nextDouble();

        System.out.println("Yükseklik giriniz: ");
        double h = input.nextDouble();

        double alan = (2 * 3.14 * Math.pow(r, 2)) + (2 * 3.14 * r * h);
        double hacim = 3.14 * Math.pow(r, 2) * h;

        System.out.println("Silindirin alanı: " + alan);
        System.out.println("Silindirin hacmi: " + hacim);
    }
}
