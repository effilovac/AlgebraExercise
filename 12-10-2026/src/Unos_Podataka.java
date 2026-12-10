import java.util.Scanner;

public class Unos_Podataka {
    public static void  main(String[] args){

        Scanner sc = new Scanner(System.in);
        System.out.println("Unesi prvi broj: ");
        int a = Integer.parseInt(sc.nextLine());  //Konverzija-pretvorba String(teksta) u broj
        System.out.println("Unesi drugi broj: ");
        int b = Integer.parseInt(sc.nextLine());

        //Unesi 2 broja, veći od unesenih brojeva zapiši u varijablu c i ispiši vrijednost varijable c
        int c;
        if (a > b) {
            c = a;
        } else {
            c = b;
        }

        //korištenje ternarnog operatora ? ako je uvjet (a>b) zadovoljen vrijednsot a se zapisuje u varijablu c, inače se zapisuje vrijednost b
        c = (a > b) ? a : b;

        System.out.println("Varijabla c ima vrijednost: " + c);

    }
}



