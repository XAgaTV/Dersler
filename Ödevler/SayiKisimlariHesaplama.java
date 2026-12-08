import java.util.Scanner;

public class SayiKisimlariHesaplama{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Ondalıklı sayı giriniz: ");
        double sayi = input.nextDouble();

        double ondalikliKisim = sayi % 1;
        ondalikliKisim = Math.round(ondalikliKisim * 100.0) / 100.0;

        double tamKisim = sayi - ondalikliKisim;

        System.out.println("Tam kısım: " + tamKisim);
        System.out.print("Ondalıklı kısım: " + ondalikliKisim);
    }
}
