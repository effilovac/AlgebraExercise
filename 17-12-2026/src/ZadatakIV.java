import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


public class ZadatakIV {
    public static void main(String[] args) {
    /*    Napišite Java program koji će omogućiti korisniku unos teksta.
                a. Program treba analizirati uneseni tekst i izvršiti sljedeće operacije:
        i. izbrojati ukupan broj riječi u tekstu
        ii. identificirati palindromske riječi (riječi koje se čitaju isto i s lijeva na desno i s desna na lijevo)
        i ispisati ih
        iii. stvoriti novi tekst zamjenom svake riječi koja počinje samoglasnikom s riječju "Java".
                b. Ispisati rezultate.
     */
        Scanner scanner = new Scanner(System.in);

        System.out.println("Unesite tekst:");
        String tekst = scanner.nextLine().trim();


        if (tekst.isEmpty()) {
            System.out.println("Niste unijeli nijednu riječ.");
            scanner.close();
            return;
        }


        String[] rijeci = tekst.split("\\s+");


        int brojRijeci = rijeci.length;


        List<String> palindromi = new ArrayList<>();
        for (String rijec : rijeci) {
            String cistaRijec = rijec.replaceAll("[^a-zA-ZčćžšđČĆŽŠĐ0-9]", "");
            if (jePalindrom(cistaRijec)) {
                palindromi.add(cistaRijec);
            }
        }


        StringBuilder noviTekst = new StringBuilder();
        for (String rijec : rijeci) {
            if (pocinjeSamoglasnikom(rijec)) {
                noviTekst.append("Java ");
            } else {
                noviTekst.append(rijec).append(" ");
            }
        }


        System.out.println("\n--- REZULTATI ANALIZE ---");
        System.out.println("Ukupan broj riječi: " + brojRijeci);

        System.out.print("Palindromske riječi: ");
        if (palindromi.isEmpty()) {
            System.out.println("Nema palindroma.");
        } else {
            System.out.println(String.join(", ", palindromi));
        }

        System.out.println("Novi tekst: " + noviTekst.toString().trim());

        scanner.close();
    }


    private static boolean jePalindrom(String rijec) {
        if (rijec.length() < 2) {
            return false;
        }
        String malaSlova = rijec.toLowerCase();
        String obrnuto = new StringBuilder(malaSlova).reverse().toString();
        return malaSlova.equals(obrnuto);
    }


    private static boolean pocinjeSamoglasnikom(String rijec) {
        String cistaRijec = rijec.replaceAll("^[^a-zA-ZčćžšđČĆŽŠĐ]+", "");
        if (cistaRijec.isEmpty()) {
            return false;
        }
        char prvoSlovo = Character.toLowerCase(cistaRijec.charAt(0));
        return "aeiou".indexOf(prvoSlovo) != -1;
    }
}
