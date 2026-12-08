import java.util.Scanner;

public class DaireAlaniHesaplama{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Açı giriniz: ");
        double x = input.nextInt();

        System.out.println("Yarıçap giriniz: ");
        double r = input.nextInt();

        double alan = (x * 3.14 * Math.pow(r, 2)) / 360;
        
        System.out.println("Daire diliminin alanı: " + alan);
    }
}
