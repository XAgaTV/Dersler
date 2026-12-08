import java.util.Scanner;

public class DereceyiCevirme{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Derece giriniz: ");
        double derece = input.nextDouble();

        double radyan = derece * 3.14 / 180;
        double grad = derece * 10 / 9;

        System.out.println("Radyan: " + radyan);
        System.out.println("Grad: " + grad);
    }
}
