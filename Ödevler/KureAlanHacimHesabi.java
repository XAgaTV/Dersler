import java.util.Scanner;

public class KureAlanHacimHesabi{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Yarıçap giriniz: ");
        double r = input.nextInt();

        double alan = 4 * 3.14 * Math.pow(r, 2);
        double hacim = (4 * 3.14 * Math.pow(r, 3)) / 3;
        
        System.out.println("Kürenin alanı: " + alan);
        System.out.println("Kürenin hacmi: " + hacim);
    }
}
