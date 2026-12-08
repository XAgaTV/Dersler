import java.util.Scanner;

public class UcgenKenarHesabi{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("İlk kenarı giriniz: ");
        double a = input.nextDouble();

        System.out.println("İkinci kenarı giriniz: ");
        double b = input.nextDouble();

        System.out.println("Açı giriniz: ");
        double x = input.nextDouble();

        double c = Math.pow(a, 2) + Math.pow(b, 2) - 2 * a * b * Math.cos(x);

        System.out.println("Üçüncü kenar: " + c);
    }
}
