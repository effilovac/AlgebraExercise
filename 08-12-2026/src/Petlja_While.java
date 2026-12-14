public class Petlja_While{
    public static void main(String[] args) {

        int a = 12;
        System.out.println("Minus iza " + a--);
        int b = 20;
        System.out.println("Minus ispred " + --b);
/*        while (a <= 30) {
            System.out.println(a);
            a++; //povećaj vrijednost varijable za 1
            a+=2 ili a = a + 2
        }  */
        while (a > 10) {
            System.out.println(a);
            a--; //smanji vrijednost varijable za 1
            --a; //smanji vrijednost varijable za 1

        }

        int c = 11;
        //Petlja do while - izvršava se makar jednom, makar uvjet bio ne istinit
        System.out.println("do while");
        do {
            System.out.println(c);
            c++;
        }  while(c < 10);

    }
}
