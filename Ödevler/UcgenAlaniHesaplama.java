import java.util.Scanner;

public class UcgenAlaniHesaplama{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Kenar uzunluğu giriniz: ");
        double x = input.nextDouble();

        System.out.println("Yükseklik giriniz: ");
        double h = input.nextDouble();

        double alan = (x * h) / 2;
        System.out.println("Üçgenin alanı: " + alan);
    }
}
