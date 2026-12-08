import java.util.Scanner;

public class BirArtiBirEksi{
    public static void main(String[] args) {
        //Kullanıcıdan veri girişi alınır.
        Scanner input = new Scanner(System.in);
        System.out.println("N sayısını giriniz: ");
        double N = input.nextInt();
        
        System.out.println("x sayısını giriniz: ");
        double x = input.nextInt();

        double sum = 0; //Toplam sıfırdan başlıyor.

        //k sayısı N sayısından küçük eşit olduğu sürece işlem yapmaya devam eder.
        for(int k = 2; k <= N; k++){
            if(k % 2 == 0)
            {
                //k sayısının 2 ile bölümünden kalan 0 ise toplama işlemi yapar.
                sum += Math.pow(x, k) / k; 
            }
            else
            {
                //k sayısının 2 ile bölümünden kalan 0 değilse çıkarma işlemi yapar.
                sum -= Math.pow(x, k) / k;
            }
        }

        System.out.println("Sonuç:" + sum); //Sonucu yazdırır.
    }
}
