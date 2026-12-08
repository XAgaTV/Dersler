import java.util.Scanner;

public class PiramitHacimHesabi{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Piramit türünü giriniz: ");
        String piramit = input.nextLine();

        double hacim;

        if (piramit.trim().equalsIgnoreCase("Üçgen Piramit") || piramit.trim().equalsIgnoreCase("Ucgen Piramit"))
        {
            System.out.println("İlk kenarı giriniz: ");
            double a = input.nextDouble();

            System.out.println("İkinci kenarı giriniz: ");
            double b = input.nextDouble();

            System.out.println("Yüksekliği giriniz: ");
            double h = input.nextDouble();

            hacim = (a * b * h) / 6;

            System.out.println(piramit + "'in hacmi " + hacim);
        }

        if (piramit.trim().equalsIgnoreCase("Kare Piramit") || piramit.trim().equalsIgnoreCase("Kare Piramit"))
        {
            System.out.println("İlk kenarı giriniz: ");
            double a = input.nextDouble();

            System.out.println("Yüksekliği giriniz: ");
            double h = input.nextDouble();

            hacim = (Math.pow(a, 2) * h) / 3;

            System.out.println(piramit + "'in hacmi " + hacim);
        }

        if (piramit.trim().equalsIgnoreCase("Dikdörtgen Piramit") || piramit.trim().equalsIgnoreCase("Dikdortgen Piramit"))
        {
            System.out.println("İlk kenarı giriniz: ");
            double a = input.nextDouble();

            System.out.println("İkinci kenarı giriniz: ");
            double b = input.nextDouble();

            System.out.println("Yüksekliği giriniz: ");
            double h = input.nextDouble();

            hacim = (a * b * h) / 3;

            System.out.println(piramit + "'in hacmi " + hacim);
        }
    }
}
