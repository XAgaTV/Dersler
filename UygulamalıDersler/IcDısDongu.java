public class IcDısDongu {
    public static void main(String[] args) {
        //Outer Loop, Dış Döngü
        
        //1'den başlayıp 10 olana kadar i sayısını bir arttırır.
        for(int i = 1; i <= 10; i++){ 
            //Inner Loop, İç Döngü
            
            //1'den başlayıp 10 olana kadar j sayısını bir arttırır.
            for(int j = 1; j <= 10; j++){
                //i ile j sayısı çarpılır.
                int sonuc = i*j;

                //Çıkan sonuç yazdırılır.
                System.out.println(i + " x " + j + " = " + sonuc);
            }
        }
    }
}
