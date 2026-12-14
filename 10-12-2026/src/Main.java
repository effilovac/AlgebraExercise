import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        //   Napišite Java program koji na ekranu ispisuje pravokutnik sastavljen od zvjezdica (*) dimenzija 4 retka i 7 stupaca.
        /*
         *******
         *****
         *****
         *****
         * */
        Scanner sc = new Scanner(System.in);
        System.out.println("Unesi broj redaka: ");
        int redovi = sc.nextInt();
        System.out.println("Unesi broj stupaca: ");
        int stupci = sc.nextInt();


        //Vanjska petlja koja ispisuje retke
        for (int i = 1; i <= redovi; i++) {//za vanjsku petlju se koristi slovo i

            // Unutarnja Petlja koja ispisuje zvjezdice u redku
            for (int j = 1; j <= stupci; j++) {   // za drugu varijablu se koristi slovo j
                System.out.print("*");
            }

            System.out.println();
        }
//        for (int i = 1; i <= 5; i++) {
//         System.out.print("*");
//        }
//        System.out.println();
//        for (int i = 1; i <= 5; i++) {
//            System.out.print("*");
//        }
//        System.out.println();
//        for (int i = 1; i <= 5; i++) {
//          System.out.print("*");
//        }
//        System.out.println();
//        for (int i = 1; i <= 1; i++) {
//            System.out.print("*");
//        }
//        System.out.println();

        //Zadatak I Napišite Java program koji na ekranu ispisuje pravokutnik sastavljen od zvjezdica (*) i ljestvi (#) dimenzija X retka i Y stupaca.
        //        /*
        //         *****
        //         #####
        //         *****
        //         #####
        //         * */
        Scanner vs = new Scanner(System.in);
        System.out.println("Unesi broj redaka: ");
        int x = sc.nextInt();
        System.out.println("Unesi broj stupaca: ");
        int y = sc.nextInt();

        for (x = 1; x <= redovi; x++) {
            System.out.print("#");

            for (y = 1; y <= stupci; y++)
                System.out.print("*");

            System.out.println();
        //Krivo ispisuje
        }

        // Zadatak II Napišite program koji ispisuje sve Armstrongove brojeve manje od 10000
                System.out.println("Armstrongovi brojevi između 1 i 10000 su:");

                for (int no = 1; no <= 10000; no++)
                {
                    int originalNumber = no;
                    int sum = 0;

                    int temp = no;
                    int digits = 0;
                    while (temp != 0)
                    {
                        digits++;
                        temp = temp / 10;
                    }

                    int currentNumber = no;
                    while (currentNumber != 0)
                    {
                        int rem = currentNumber % 10;
                        int power = 1;

                        for (int i = 0; i < digits; i++)
                        {
                            power = power * rem;
                        }

                        sum = sum + power;
                        currentNumber = currentNumber / 10;
                    }

                    if (sum == originalNumber)
                    {
                        System.out.println(originalNumber);
                    }

 /*             1. Outer Loop: Checking Every Number

                    for (int no = 1; no <= 10000; no++) {

                • This loop goes through every number (no) starting from 1 up to 10,000.
                • Inside this loop, originalNumber = no saves a copy of the number being tested, and sum = 0 prepares a variable to hold the total sum of the powered digits.

                2. First while Loop: Counting the Digits


                        int temp = no;
                        int digits = 0;
                        while (temp != 0) {
                            digits++;
                            temp = temp / 10;
                        }

                • To know what power to raise each digit to, the program counts how many digits no has.
                • Using a temporary copy (temp), it repeatedly divides the number by 10 (which removes the last digit in integer division) and adds 1 to digits until temp reaches 0.

                        3. Second while Loop: Extracting Digits & Calculating Powers


                        int currentNumber = no;
                        while (currentNumber != 0) {
                            int rem = currentNumber % 10;
                            int power = 1;

                            for (int i = 0; i < digits; i++) {
                                power = power * rem;
                            }

                            sum = sum + power;
                            currentNumber = currentNumber / 10;
                        }

                • int rem = currentNumber % 10;: The modulo operator (%) gets the remainder when divided by 10, effectively isolating the last digit of currentNumber.
                • Inner for loop: Instead of using Math.pow(), this loop manually multiplies rem by itself digits times to calculate \(\text{rem}^{\text{digits}}\).
                • sum = sum + power;: Adds that result to the running total.
                • currentNumber = currentNumber / 10;: Drops the last digit so the next iteration processes the next digit to the left.

                4. Final Check and Output


                        if (sum == originalNumber) {
                            System.out.println(originalNumber);
                        }

                • Once all digits have been processed, the code compares the calculated sum to the originalNumber. If they match, it prints the number to the console (such as 1, 2, ..., 153, 370, 371, 407, 1634, 8208, 9474).
                Key concepts:
                • Modulo Operator — Using % 10 combined with integer division (/ 10) is a standard programming pattern for extracting and processing individual digits of a number from right to left.
                • Nested Loops — Placing loops inside other loops allows a program to perform multi-step calculations (like counting digits and raising powers) independently for every item in a larger range.
*/
                    }
            }
        }


