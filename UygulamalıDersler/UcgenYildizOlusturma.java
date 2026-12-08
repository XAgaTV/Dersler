import java.util.Scanner;

public class UcgenYildizOlusturma{
    public static void main(String[] args) {
        //Kullanıcıdan veri girişi alınır.
        Scanner input = new Scanner(System.in);
        System.out.println("N sayısını giriniz: ");
        int N = input.nextInt();
        
        //i sayısı başta sıfıra eşitlenir ve N sayısından küçükse döngü çalışır.
        for (int i = 0; i < N; i++){

            //j sayısı başta sıfıra eşitlenir ve i sayısından küçük eşitse döngü çalışır.
            for (int j = 0; j <= i; j++){
                //Yıldız yazdırır.
                System.out.print("*");
            }

            System.out.println(); //Diğer döngünün dışındayken alt satıra geçer.
        }
    }
}
