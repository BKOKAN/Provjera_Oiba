import java.util.Scanner;

public class Provjera_Oiba {
    public static void main(String... args){
        Scanner input = new Scanner(System.in);
        System.out.println("Unesite OIB: ");
        String oib = input.nextLine();

        int pocetniBroj = 10;
        int zadnjaZnamenka = Character.getNumericValue(oib.charAt(10));

        for (int i = 0; i < 10; i++){
            int znamenka = Character.getNumericValue(oib.charAt(i));
            pocetniBroj = pocetniBroj + znamenka;
            pocetniBroj = pocetniBroj % 10;

            if(pocetniBroj == 0){
                pocetniBroj = 10;
            }

            pocetniBroj = pocetniBroj * 2;
            pocetniBroj = pocetniBroj % 11;
        }

        int kontrola = 11 - pocetniBroj;
        if (pocetniBroj == 10){
            kontrola = 0;
        }

        if (kontrola == zadnjaZnamenka){
            System.out.println("Oib je ispravan");
        } else {
            System.out.println(" OIB je neispravan");
        }
    }
}
