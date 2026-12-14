import java.time.LocalDateTime;

public class Vrijeme {
    public static void main(String[] args) {
//        CTRL + SPACE dovršavanje naziva naredbe koju započnemo pisati
        LocalDateTime dt = LocalDateTime.now();
        System.out.println("Dan:" + dt.getDayOfMonth());
        System.out.println("Mjesec:" + dt.getMonth());
        System.out.println("Sat:" + dt.getHour());
        System.out.println("Trenutno vrijeme:" + dt);



    }
}
