import java.util.Scanner;

public class  ZadatakII{
    public static void main(String[] args) {

        /* Zadatak II  Napišite Java program koji će omogućiti korisniku unos niza (polja) cijelih brojeva.a. Program treba pronaći i ispisati najmanji i najveći broj u nizu.*/
        Scanner unos = new Scanner(System.in);

        System.out.print("Unesite broj elemenata u polju: ");
        int n = unos.nextInt();


        if (n <= 0) {
            System.out.println("Broj elemenata mora biti veći od 0.");
            unos.close();
            return;
        }

        int[] polje = new int[n];


        System.out.println("Unesite " + n + " cijelih brojeva:");
        for (int i = 0; i < n; i++) {
            System.out.print("Element [" + i + "]: ");
            polje[i] = unos.nextInt();
        }


        int min = polje[0];
        int max = polje[0];

        for (int i = 1; i < polje.length; i++) {
            if (polje[i] < min) {
                min = polje[i];
            }
            if (polje[i] > max) {
                max = polje[i];
            }
        }
        System.out.println("\nNajmanji broj u nizu je: " + min);
        System.out.println("Najveći broj u nizu je: " + max);

        unos.close();

    }
}
