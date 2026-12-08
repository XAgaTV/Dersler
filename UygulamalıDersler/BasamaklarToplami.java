import java.util.Scanner;

public class BasamaklarToplami{
    public static void main(String[] args) {
        //Kullanıcıdan veri girişi alınır.
        Scanner input = new Scanner(System.in);
        System.out.println("N sayısını giriniz: ");
        int N = input.nextInt();
        int sayac = 0; //Sayaç 0 olarak tanımlanır.
        int toplam = 0; //Toplam 0 olarak tanımlanır.
        
        while(N > 0){ //N sayısı sıfırdan büyük olduğunda döngü çalışır.
            toplam += N%10; //N sayısından çıkan kalan toplama eklenir.
            N = N/10; //N sayısı 10'a bölünür.
            sayac++; //Sayaç 1 arttırılır.
        }
    }
}
