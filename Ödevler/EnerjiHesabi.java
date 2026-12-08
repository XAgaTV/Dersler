import java.util.Scanner;

public class EnerjiHesabi{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Kütle giriniz: ");
        double m = input.nextDouble();

        System.out.println("Yükseklik giriniz: ");
        double h = input.nextDouble();

        System.out.println("Hız giriniz: ");
        double v = input.nextDouble();

        double g = 9.8;

        double potansiyelEneji = m * g * h;
        double kinetikEnerji = (m * Math.pow(v, 2)) / 2;

        System.out.println("Potansiyel Enerji: " + potansiyelEneji);
        System.out.println("Kinetik Enerji: " + kinetikEnerji);
    }
}
