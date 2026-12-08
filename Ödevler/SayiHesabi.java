import java.util.Scanner;

public class SayiHesabi{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Sayı giriniz: ");
        double x = input.nextDouble();

        double sayininKaresi = Math.pow(x, 2);
        double sayininKupu = Math.pow(x, 3);
        double sayininKarekoku = Math.sqrt(x);

        System.out.println("Sayının karesi: " + sayininKaresi);
        System.out.println("Sayının küpü: " + sayininKupu);
        System.out.println("Sayının karekökü: " + sayininKarekoku);
    }
}
