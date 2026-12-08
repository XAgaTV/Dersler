import java.util.Scanner;

public class NDegerineGoreIslem{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("N değerini giriniz: ");
        double N = input.nextDouble();

        double toplam = 0;
        double carpim = 1;
        double ciftToplam = 0;

        double sayac1;
        double sayac2;
        double sayac3;

        if (N > 20)
        {
            for (sayac1 = 10; sayac1 <= N; sayac1++)
            {
                toplam = toplam + sayac1;
            }

            for (sayac2 = 5; sayac2 <= N; sayac2++)
            {
                if (sayac2 % 2 != 0)
                {
                    carpim = carpim * sayac2;
                }
            }

            for (sayac3 = 14; sayac3 <= N; sayac3++)
            {
                if (sayac3 % 2 == 0)
                {
                    ciftToplam = ciftToplam + sayac3;
                }
            }

            System.out.println("10'dan " + N + " sayısına kadar olan sayıların toplamı: " + toplam);
            System.out.println("5'den " + N + " sayısına kadar olan tek sayıların çarpımı: " + carpim);
            System.out.println("14'den " + N + " sayısına kadar olan çift sayıların toplam: " + ciftToplam);
        }
        else
        {
            System.out.println("Girilen " + N + " değeri 20'den küçük!");
        }
    }
}
