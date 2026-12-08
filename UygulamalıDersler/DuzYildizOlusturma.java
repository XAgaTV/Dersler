import java.util.Scanner;

public class DuzYildizOlusturma {
    public static void main(String[] args) {
        //Kullanıcıdan veri girişi alınır.
        Scanner input = new Scanner(System.in);
        System.out.println("N sayısını giriniz: ");
        int N = input.nextInt();
        
        //i sayısı başta sıfıra eşitlenir ve N sayısından küçükse döngü çalışır.
        for (int i = 0; i < N; i++){
            System.out.print("*");
        }

        System.out.println(); //Alt satıra geçer.
    }
}
