import java.util.Scanner;

public class HipotenusHesaplama{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("1. kenar uzunluğunu giriniz: ");
        double a = input.nextDouble();

        System.out.println("2. kenar uzunluğunu giriniz: ");
        double b = input.nextDouble();

        double c = Math.sqrt(Math.pow(a, 2) + Math.pow(b, 2));
        System.out.println("Hipotenüsün uzunluğu: : " + c);
    }
}
