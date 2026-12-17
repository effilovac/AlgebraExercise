import java.util.Scanner;


public class ZadatakIII {
    public static void main(String[] args){

    /*    Napišite Java program koji će omogućiti korisniku unos OIB-a.
                a. Provjerite je li uneseni OIB valjan prema pravilima provjere OIB-a u Hrvatskoj:
        i. OIB mora imati 11 znamenki
        ii. prvih 10 znamenki OIB-a predstavlja identifikacijski broj, a 11. znamenka je kontrolna
                znamenka
        iii. kontrolna znamenka izračunava se pomoću algoritma koji koristi prvih 10 znamenaka

        iv. algoritam možete pronaći ovdje: https://regos.hr/app/uploads/2018/07/KONTROLA-OIB-
        a.pdf

        b. Ispisati rezultat provjere.

     */
        Scanner scanner = new Scanner(System.in);

        System.out.print("Unesite OIB (11 znamenki): ");
        String oib = scanner.nextLine().trim();

        if (jeValjanOIB(oib)) {
            System.out.println("Uneseni OIB je VALJAN.");
        } else {
            System.out.println("Uneseni OIB NIJE valjan.");
        }

        scanner.close();
    }

    public static boolean jeValjanOIB(String oib) {
        if (oib == null || !oib.matches("\\d{11}")) {
            return false;
        }

        int meduostatak = 10;

        for (int i = 0; i < 10; i++) {
            int znamenka = Character.getNumericValue(oib.charAt(i));

            meduostatak = meduostatak + znamenka;
            meduostatak = meduostatak % 10;

            if (meduostatak == 0) {
                meduostatak = 10;
            }

            meduostatak = meduostatak * 2;
            meduostatak = meduostatak % 11;
        }

        int kontrolnaZnamenka = 11 - meduostatak;
        if (kontrolnaZnamenka == 10) {
            kontrolnaZnamenka = 0;
        }

        int zadnjaZnamenka = Character.getNumericValue(oib.charAt(10));
        return kontrolnaZnamenka == zadnjaZnamenka;
    }
}


