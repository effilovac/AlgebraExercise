import java.util.Scanner;

public class Unos_konzola {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Unesi prvi broj: ");
        int a = sc.nextInt();
        System.out.println("Unesi drugi broj: 1");
        int b = sc.nextInt();

        System.out.println(" Prvi broj je: " + a + " ,a drugi broj: " + b);
        System.out.println(" Zbroj brojeva: " + (a + b));
    }
}
