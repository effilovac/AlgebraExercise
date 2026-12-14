import java.util.Scanner;

public class Main {
    public static void main(String[] args){
       /* Napišite program koji učitava broj koji predstavlja iznos u eurima koji prodavačica treba uzvratiti klijentu.
        (Demo klase Scanner) Prodavačica uvijek uzvraća u najvećim novčanicama (kovanicama).
                Program treba ispisati u koliko kojih novčanica (kovanica) treba uzvratiti.
                Novčanice eura imaju vrijednost 500, 200, 100, 50, 20, 10 i 5 eura, a kovanice su od 2, 1, 0.50, 0.20, 0.10, 0.05, 0.02 i 0.01 eura.
                Hint:
        Kod klase Scanner koristiti
        sc.nextDouble() ili
        Double.parseDouble(sc.nextLine());

        Npr. ako je unesena vrijednost 1978, program treba ispisati:

        Morate uzvratiti:
        3*500

        2*200

        1*50

        1*20

        1*5

        1*2

        1*1
        */
        Scanner sc = new Scanner(System.in);
        System.out.println("Unesite iznos u eurima: ");
        double iznos = Double.parseDouble(sc.nextLine().replace(',', '.'));

        long preostaloCenti = Math.round(iznos * 100);

        int[] Centi = {
                50000, 20000, 10000, 5000, 2000, 1000, 500,
                200, 100, 50, 20, 10, 5, 2, 1
        };

        String[] Novčanice = {
                "500", "200", "100", "50", "20", "10", "5",
                "2", "1", "0.50", "0.20", "0.10", "0.05", "0.02", "0.01"
        };

        System.out.println("Morate uzvratiti: ");

        for (int i = 0; i < Centi.length; i++) {
            long komada = preostaloCenti / Centi[i];
            if (komada > 0) {
                System.out.println(komada + " x " + Novčanice[i]);
                preostaloCenti %= Centi[i];
            }
        }
/*
    798
    798 * 100 = 79800
    79800 / 50000 = 1
    79800 % 50000 = 1
    1 * 50000, 50000 = 29800
    9800 / 5000 = 1
    1 * 5000 = 1 = 4800
    4800 / 2000 = 2 = 800
    800 / 500 = 1 = 400
    400 / 200 = 2
 */
        sc.close();
    }
}
