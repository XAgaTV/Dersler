import java.util.Scanner;

public class NegatiftenPozitifeCevirme{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Sayı giriniz: ");
        double sayi = input.nextDouble();

        if (sayi >= 0)
        {
            System.out.println("Sayı: " + sayi);
        }
        else
        {
            sayi = sayi * -1;
            System.out.println("Sayı: " + sayi);
        }
    }
}
