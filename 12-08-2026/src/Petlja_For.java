public class Petlja_For {
    public static void main(String[] args) {
        for (int i = 0; i <= 10; i++) {
            System.out.println(" Broj: " + i);
        }
        //Napredna for varijabla//Petlja forreach - enhanced for
        int[] brojevi = {2, 3, 4, 5, 6, 9};
        for (int i : brojevi) {
            System.out.println(i);
        }
        //Zadatak I - zbrojiti sve parne brojeve od 99 do 201
        //Zadatak II - izračunaj umnožak brojeva između 44 i 55

        System.out.println("*****Zbroj svih parnih brojeva od 99 - 201*****");
        int sum = 0;
        for (int i = 100; i <= 200; i += 2) {
            sum += i;
        }

        System.out.println("Zbroj parnih brojeva od 99 do 201 je: " + sum);


        System.out.println("*****Umnožak brojeva između 44 i 55*****");
        long umnozak = 1L;

        for (int i = 45; i < 55; i++) {
            umnozak *= i;
        }

        System.out.println("Umnožak: " + umnozak);
    }
}


