import java.util.Scanner;

public class TersUcgenYildizOlusturma{
    public static void main(String[] args) {
        //Kullanıcıdan veri girişi alınır.
        /*Scanner input = new Scanner(System.in);
        System.out.println("N sayısını giriniz: ");
        int N = input.nextInt();
        
        //i sayısı başta sıfıra eşitlenir ve N sayısından küçükse döngü çalışır.
        for (int i = 0; i < N; i++){

            //j sayısı başta N sayısına eşitlenir ve i sayısından büyükse döngü çalışır.
            for (int j = N; j > i; j--){
                //Yıldız yazdırır.
                System.out.print("*");
            }

            System.out.println(); //Diğer döngünün dışındayken alt satıra geçer.
        }*/

        //HOCANIN YAPTIĞI
        //Kullanıcıdan veri girişi alınır.
        Scanner input = new Scanner(System.in);
        System.out.println("N sayısını giriniz: ");
        int N = input.nextInt();
        
        //i sayısı başta 1'e eşitlenir ve N sayısından küçük eşitse döngü çalışır.
        for (int i = 1; i <= N; i++){

            //j sayısı başta 1'e eşitlenir ve N-i+1 sayısından küçük eşitse döngü çalışır.
            for (int j = 1; j <= N-i+1; j++){
                //Yıldız yazdırır.
                System.out.print("*");
            }

            System.out.println(); //Diğer döngünün dışındayken alt satıra geçer.
        }
    }
}
