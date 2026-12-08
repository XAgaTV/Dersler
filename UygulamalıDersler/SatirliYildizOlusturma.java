import java.util.Scanner;

public class SatirliYildizOlusturma{
    public static void main(String[] args) {
        //Kullanıcıdan veri girişi alınır.
        Scanner input = new Scanner(System.in);
        System.out.println("N sayısını giriniz: ");
        int N = input.nextInt();
        
        //i sayısı başta 1'e eşitlenir ve N sayısından küçük eşitse döngü çalışır.
        for (int i = 1; i <= N; i++){

            //j sayısı başta 1'e eşitlenir ve N sayısından küçük eşitse döngü çalışır.
            for (int j = 1; j <= N; j++){
                //
                if((i + j) % 2 == 0) //i ve j sayılarının toplamı 2'ye tam bölünüyorsa yılız yazdırır.
                {
                    //Yıldız yazdırır.
                    System.out.print("*");
                }
                else //i ve j sayılarının toplamı 2'ye tam bölünmüyorsa boşluk bırakır.
                {
                    System.out.print(" "); //Çaprazlama için boşluk bırakır.
                }
            }

            System.out.println(); //Diğer döngünün dışındayken alt satıra geçer.
        }
    }
}
