import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
    /*    Zadatak I Napišite program u Javi koji će učitati niz znakova (string) sa standardnog ulaza i okrenuti redoslijed riječi u unesenom stringu. Prikazati transformirani string s obrnutim redoslijedom riječi.
                - Primjer ulaza: Dobar dan svima
                - Primjer izlaza: svima dan Dobar
    */
        Scanner sc = new Scanner(System.in);

        System.out.println("Unesite rečenicu: ");
        String unos = sc.nextLine();

        String[] rijeci =  unos.trim().split("\\s+");

        StringBuilder rezultat = new StringBuilder();

        for(int i = rijeci.length -1; i >= 0; i--) {
            rezultat.append(rijeci[i]);

            if(i > 0) {
                rezultat.append(" ");
            }
        }
        System.out.println("Obrnuti redosljed: " + rezultat.toString());
        sc.close();
    }
}

