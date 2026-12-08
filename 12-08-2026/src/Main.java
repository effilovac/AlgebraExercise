public class Main {
    public static void main(String[] args) {
        int a = 22;

        System.out.println("*****Primjeri uvjetovanja*****");
        System.out.println();

//        if (a > 30) {
//            System.out.println("Broj " + a + " je veći od traženog!");
//          }
//        else {
//            System.out.println("Broj " + a + " nije manji od traženog!");
//        }

//        Proširenje if...else naredbi!
        if (a > 30) {
            System.out.println("Broj " + a + " je veći od traženog!");
        } else if (a == 30) { //provjera je li varijabla a jednaka (==) broju 30!
            System.out.println("Broj " + a + " je jednak broju 30!");
        } else {
            // ako izraz u zagradi nije istinit, izvršsava se else blok naredba!
            System.out.println("Broj " + a + " nije manji od traženog!");
        }

        //Zadatak I: ovisno o unesenoj ocjeni 1 - 5 ispiši tekstualnu vrijednost ocjene
        int b = 1;
        {

            System.out.println("*****Primjer Zadatka*****");
            System.out.println();

            if (b == 5) {
                System.out.println("Ocjena" + b + " Odličan!");
            } else if (b == 4) {
                System.out.println("Ocjena " + b + " Vrlo dobar!");
            } else if (b == 3) {
                System.out.println("Ocjena " + b + " Dobar!");
            } else if (b == 2) {
                System.out.println("Ocjena " + b + " Dovoljan!");
            }
//            else  if(b > 2) {

//                System.out.println( b + "Prošao si!");
//            }
//            else if (b < 2) {

//                System.out.println( b + "Pao si!");
//            }

               else {
                System.out.println("Pao si! " + b + " Nedovoljan!");
            }

                    System.out.println("*****Naredba Switch*****");
                    System.out.println();
                    int ocjena = 3;

                    switch(ocjena){
                        case 1:
                            System.out.println("Nedovoljan!");
                            break;
                    case 2:
                        System.out.println("Dovoljan!");
                        break;
                    case 3:
                        System.out.println("Dobar!");
                        break;
                    case 4:
                        System.out.println("Vrlo dobar!");
                        break;
                    case 5:
                        System.out.println("Odličan!");
                        break;
                        default:
                            System.out.println("Nije upisana pravilna Ocjena!");
                }
            System.out.println("*****Provjera parni/neparni brojevi*****");
            System.out.println();
            int brojevi = 3;

            switch(brojevi){
                case 1:
                case 3:
                case 5:
                    System.out.println("Neparan broj!");
                  break;
                case 2:
                case 4:
                    System.out.println("Paran broj!");
                    break;
                default:
                    System.out.println("Nije upisan pravilan broj!!");
            }

            // Zadatak  II Na osnovu unesenog dana ispiši je li uneseni dan radni dan ili vikend. Pokrijte slučaj i kada je uneseni dan nepostojeći dan u tjednu.
            System.out.println("*****Radni/Neradni dani*****");
            System.out.println();
            String dan = "utorak";

            switch(dan){
                case "ponedjeljak":
                case "utorak":
                case "srijeda":
                case "četvrtak":
                case "petak":
                    System.out.println("Radni dan!");
                    break;
                case "subota":
                case "nedjelja":
                    System.out.println("Neradni dan!");
                    break;
                default:
                    System.out.println("Upisan je nepostojeći dan!");
            }
            }
        }
    }

