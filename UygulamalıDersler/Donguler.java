public class Donguler {
    public static void main(String[] args) {
        //Sayaç 1'den 10'a kadar olan sayıların toplamnını ekrana yazdırır.

        /*
        int sayac = 1; //Sayac 1'den başlıyor.
        int sum = 0; //Toplam 0'dan başlıyor.

        while(sayac <= 10){ //Sayaç 10'dan küçük eşit olduğu durumda işlem devam eder.
            sum += sayac; //Toplam sayaçtaki sayı kadar arttırılır.
            sayac ++; //Sayaç 1 arttırılır.
        }
        */

        int sayac; //Sayaç tanımlanır.
        int sum = 0; //Toplam 0'dan başlıyor.
        // Başlangıç / Koşul  /  Artırım
        for(sayac = 1; sayac <= 10; sayac++){
            sum += sayac; //Toplam sayaçtaki sayı kadar arttırılır.
        }
    }
}
