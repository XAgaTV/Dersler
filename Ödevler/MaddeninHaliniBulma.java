import java.util.Scanner;

public class MaddeninHaliniBulma{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Madde giriniz: ");
        String madde = input.nextLine();

        System.out.println("Sıcaklık giriniz: ");
        double sicaklik = input.nextDouble();
        
        double donmaNoktasi;
        double kaynamaNoktasi;

        if (madde.equals("Su"))
        {
            donmaNoktasi = 0;
            kaynamaNoktasi = 100;

            if (sicaklik < donmaNoktasi)
            {
                System.out.println(madde + " katı halde.");
            }
            else if (sicaklik < kaynamaNoktasi)
            {
                  System.out.println(madde + " sıvı halde.");
            }
            else
            {
                System.out.println(madde + " gaz halde.");
            }
        }

        if (madde.equals("Etil Alkol"))
        {
            donmaNoktasi = -114.1;
            kaynamaNoktasi = 78.4;

            if (sicaklik < donmaNoktasi)
            {
                System.out.println(madde + " katı halde.");
            }
            else if (sicaklik < kaynamaNoktasi)
            {
                  System.out.println(madde + " sıvı halde.");
            }
            else
            {
                System.out.println(madde + " gaz halde.");
            }
        }

        if (madde.trim().equalsIgnoreCase("Cıva") || madde.trim().equalsIgnoreCase("Cıva"))
        {
            donmaNoktasi = -38.8;
            kaynamaNoktasi = 356.7;

            if (sicaklik < donmaNoktasi)
            {
                System.out.println(madde + " katı halde.");
            }
            else if (sicaklik < kaynamaNoktasi)
            {
                  System.out.println(madde + " sıvı halde.");
            }
            else
            {
                System.out.println(madde + " gaz halde.");
            }
        }
    }
}
