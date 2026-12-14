public class Osnova_Jave {
    public static void main(String[] args) {
//        cijeli
           byte a = 55;
           int b = 454;
           long c = (long)121312L;
//         decimalni
           float d = 3.14f;
           double e = 3.14;
//         znakovi
           char f = 'a';
           char g = '\u0042';
//         boolean
           boolean h = true;
           boolean i = false;

//         System.out.println(g);

           int baze = 5;
           int algoritmi = 4;
           int praktikum = 3;
           int osnove = 3;
//         Rezultat: 3.75

//      int prosjek = (baze + algoritmi + praktikum + osnove)/4; rezultat: 3
//      double prosjek = (baze + algoritmi + praktikum + osnove)/4; rezultat: 3.0
        double prosjek = (double)(baze + algoritmi + praktikum + osnove)/4;  // rezultat: 3.75

           System.out.println("Prosjek:" + prosjek);

           System.out.println("Broj PI:" + Math.PI);
           System.out.println("Kvadriranje brojem 2:" + Math.pow(baze,4));
           System.out.println("Korijen odredenog broja:" + Math.sqrt(500));
           System.out.println("Korijen određenog broja:" + Math.sqrt(b));


//         Isprobaj zaokruživanjem te ispis apsolutne vrijednosti round, abs

          double broj = -15.7;
          double apsolutno = Math.abs(broj);

          System.out.println("Apsolutna vrijednost: " + apsolutno); // Ispis: 15.7

          double broj2 = 4.3;

          System.out.println(Math.round(broj2)); // Ispis: 4 //Standardno zaokruživanje
          System.out.println(Math.ceil(broj2));  // Ispis: 5.0 //Zaokruživanje na veći broj
          System.out.println(Math.floor(broj2)); // Ispis: 4.0 //Zaokruživanje na manji broj

         double number = 12.34567;

        // %.2f označava ispis na 2 decimale, a %n prelazak u novi red
        System.out.printf("Zaokruženo na 2 decimale: %.2f%n" , number); // Ispis: 12.35

        //W3 School EXAMPLES
        System.out.println(Math.round(0.60));
        System.out.println(Math.round(0.40));
        System.out.println(Math.round(5));
        System.out.println(Math.round(5.1));
        System.out.println(Math.round(-5.1));
        System.out.println(Math.round(-5.9));










    }


}
