import java.util.Scanner;

public class SayiSiralama{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("İlk sayıyı giriniz: ");
        double a = input.nextDouble();

        System.out.println("İkinci sayıyı giriniz: ");
        double b = input.nextDouble();

        System.out.println("Üçüncü sayıyı giriniz: ");
        double c = input.nextDouble();

        if (a < b)
        {
            double yedek = a;
            a = b;
            b = yedek;
        }

        if (a < c)
        {
            double yedek2 = a;
            a = c;
            c = yedek2;
        }

        if (b < c)
        {
            double yedek3 = b;
            b = c;
            c = yedek3;
        }

        System.out.println(a + " >= " + b + " >= " + c);
    }
}
