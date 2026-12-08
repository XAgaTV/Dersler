import java.util.Scanner;

public class CosAcilimi{
    public static void main(String[] args) {
        //Kullanıcıdan veri girişi alınır.
        Scanner input = new Scanner(System.in);
        System.out.println("N sayısını giriniz: ");
        double N = input.nextInt();

        System.out.println("x sayısını giriniz: ");
        double x = input.nextInt();

        double sum = 0; //Toplam sıfırdan başlıyor.

        //k sayısı N sayısından küçük eşit olduğu sürece işlem yapmaya devam eder.
        for(int k = 0; k <= N; k++){
            int fact = 1; //Faktoriyel 1'den başlıyor.

            //Faktoriyel hesabı yapılır.
            for(int i = 1; i <= 2*k; i++){
                fact = fact*i;
            }

            sum += Math.pow(-1, k+2) *Math.pow(x, 2*k)/fact;
        }

        System.out.println("Sonuç:" + sum); //Sonucu yazdırır.
    }
}
