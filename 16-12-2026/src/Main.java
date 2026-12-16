import javax.sound.midi.SysexMessage;

public class Main {
    public static void main(String[] args) {

        String test = "Danas je srijeda!";
        String test1 = "\tDanas je srijeda!\n";
        String test2 = "\u0044anas je srijeda!";

        System.out.print(test + test1 + test2);
        System.out.println("****Metoda Klase String*****");
        System.out.println("Duljina stringa:  " + test.length());
        System.out.println("Znak na indexu:  " + test.charAt(0));
        System.out.println("Gdje se nalazi znak?  " + test.indexOf('s'));
        System.out.println("Ends with: " + test.endsWith("as"));
        System.out.println("Ends with-1: " + test.endsWith("a!"));
        System.out.println("Pretvori u velika slova: " + test.toUpperCase());
        System.out.println("Pretvori u mala slova: " + test.toLowerCase());
        System.out.println("Uklananje razmaka: " + test1);
        System.out.println("Uklananje razmaka: " + test1.trim());
        System.out.println("Uklananje stringa: " + test1.split("\\s"));
        System.out.println("Usporedba stringa: " + test == test2);
        System.out.println("Usporedba stringa: " + test.equals(test2));

        System.out.println("****Usporedba Stringova****");

        String rijec = "Maja";
        String rijec1 = new String("Maja");
        System.out.println(rijec);
        System.out.println(rijec1);
        System.out.println(rijec == rijec1);
        System.out.println("Usporedba stirngova: " + rijec.equals(rijec1));


    }
}




