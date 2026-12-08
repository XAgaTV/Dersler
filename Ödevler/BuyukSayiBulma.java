import java.util.Scanner;

public class BuyukSayiBulma{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("İlk sayıyı giriniz: ");
        double a = input.nextDouble();

        System.out.println("İkinci sayıyı giriniz: ");
        double b = input.nextDouble();

        if (a > b)
        {
            System.out.println(a + " sayısı " + b + " sayısından büyük.");
        }
        else
        {
            System.out.println(b + " sayısı " + a + " sayısından büyük.");
        }
    }
}
