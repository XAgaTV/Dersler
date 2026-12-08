import java.util.Scanner;

public class UcgenTuruBelirleme{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("İlk kenarı giriniz: ");
        double x = input.nextDouble();

        System.out.println("İkinci kenarı giriniz: ");
        double y = input.nextDouble();

        System.out.println("Üçüncü kenarı giriniz: ");
        double z = input.nextDouble();

        if (x == y && x == z)
        {
            System.out.println("Üçgen türü eşkenar üçgen.");
        }
        else if (x == y && !(x == z))
        {
            System.out.println("Üçgen türü ikizkenar üçgen.");
        }
        else
        {
            System.out.println("Üçgen türü çeşitkenar üçgen.");
        }   
    }
}
