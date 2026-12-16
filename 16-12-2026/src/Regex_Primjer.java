import java.util.Scanner;

public class Regex_Primjer {
    public static void main(String[] args){

        String text = "hh ee  lll ooo";
//        String[] znakovi = text.split(" ");
        String[] znakovi = text.split("\\s");
        for(String s : znakovi){
            System.out.println(s);
        }
        /*   Zadatak 1:

        Napišite program koji učitava niz znakova sa standardnog ulaza i ispisuje koliko ima slova, koliko brojeva i koliko "ostalih znakova". Npr. ako je uneseni niz znakova "Danas je 27.02.2010.", program treba ispisati:

        Slova: 7
        Brojevi: 8
        Ostali znakovi: 5
       */

        Scanner sc = new Scanner(System.in);

        System.out.println("Unesite niz znakova: ");
        String input = sc.nextLine();

        int letters = 0;
        int digit = 0;
        int rest = 0;

        for(int i=0; i < input.length(); i++) {
            char symbol = input.charAt(i);

            if (Character.isLetter(symbol)) {
                letters++;
            } else if (Character.isDigit(digit)) {
                digit++;
            } else {
                rest++;
            }
        }
            System.out.println("Slova: " + letters);
            System.out.println("Brojevi: " + digit);
            System.out.println("Ostali znakovi: " + rest);

            sc.close();
        }
    }

