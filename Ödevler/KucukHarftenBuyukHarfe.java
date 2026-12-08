import java.util.Scanner;

public class KucukHarftenBuyukHarfe{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Metinsel ifade giriniz: ");
        String metin = input.nextLine();

        metin = metin.toUpperCase();

        System.out.println("Metinsel ifadenin büyütülmüş hali: " + metin);
    }
}
