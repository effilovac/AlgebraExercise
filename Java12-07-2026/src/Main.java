
public class Main {
    public static void main(String[] args) {
        int suma = 0;

        for (int i = 1; i <= 100; i++) {
            if (i % 2 == 0) {
                suma += i;
//                suma = suma + i
            }
        }

        System.out.printf("Suma parnih brojeva manjih ili jednakih od 100 iznosi: %d\n", suma);

    }
}


