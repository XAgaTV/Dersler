import java.util.Scanner;

public class ToplamHesaplama{
    public static void main(String[] args) {
        //Kullanıcıdan veri girişi alınır.
        Scanner input = new Scanner(System.in);
        System.out.println("N sayısını giriniz: ");
        double N = input.nextInt();
        
        System.out.println("x sayısını giriniz: ");
        double x = input.nextInt();

        double sum = 0; //Toplam sıfırdan başlıyor.

        //k sayısı N sayısından küçük eşit olduğu sürece işlem yapmaya devam eder.
        for(int k = 1; k <= N; k++){
            sum += Math.pow(x, k) / k;
        }

        System.out.println("Sonuç:" + sum); //Toplamı yazdırır.
    }
}
