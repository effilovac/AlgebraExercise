import jdk.jshell.EvalException;

import java.lang.reflect.Array;
import java.util.Arrays;

public class Java_Polja {
    public static void main(String[] args){

        int[] brojevi = new int[5];
        brojevi[0] = 11;
        brojevi[1] = 22;
        brojevi[2] = 43;
        brojevi[3] = 55;
        brojevi[4] = 66;
//        brojevi[5] = 77;

        System.out.println("***Ispis sadržaja kolekcije/polja***");
        for( int i : brojevi) {
            System.out.println(i);
        }

        int[] poljeCijelihBrojeva = new int[] { 2, 4 ,6 ,8 ,10};
        int[] poljeCijelihBrojeva1 = { 2, 4 ,6 ,8, 10};

        System.out.println("***Ispis pojedinih index polja***");
        System.out.println("index 3.:" + poljeCijelihBrojeva[3]);
//        System.out.println("index 6.:" + poljeCijelihBrojeva[6]);

        System.out.println("***Ispis veličine polja***");
        System.out.println("Veličine polja je :" + poljeCijelihBrojeva1.length);

        System.out.println("***Sortiranje polja***");
        Arrays.sort(poljeCijelihBrojeva1);
        for(int i : poljeCijelihBrojeva1){
            System.out.println(i);
        }
        System.out.println("***Ispis unatrag***");
        for( int i = poljeCijelihBrojeva.length-1; i >= 0; i--){
            System.out.println(poljeCijelihBrojeva[i]);
        }
        System.out.println("***Metoda fill***");
        Arrays.fill(poljeCijelihBrojeva, 3);
        for(int i : poljeCijelihBrojeva) {
            System.out.println(i);
        }

        //Napišite program koji traži unos 7 vrijednosti godina, pohraniti vrijednosti u polje i nakon toga ispisuje jesu li te godine prijestupne ili ne.
        //Godina je prijestupna ako je djeljiva sa 4, nije djeljiva sa 100, osim ako je djeljiva sa 400.
    }
}
