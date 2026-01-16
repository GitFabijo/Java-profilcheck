/**
* Programm kontorlliert Alter und überprüft Status, ob Lehre möglich 
* ist und ob Erziehungsberechtigte ab dem Alter relevant sind. Gibt Namen
* Sowie Ziel aus 
*/

public class ProfilCheck {
    public static void main(String[] args) {
        String name ="Fabijo";
        int alter = 17;
        String ziel ="Software Engineer";

        System.out.println("Name: " +name);
        System.out.println("Alter: " +alter);
        System.out.println("Ziel: " +ziel);

        // 1) Status : minderjährig oder volljährig
        if(alter >= 18) {
            System.out.println("Status: volljährig");
        } else {
            System.out.println("Status: minderjährig");
        }
        // 2) Empfehlung: Lehre möglich?
        if(alter >= 16) {
            System.out.println("Empfehlung: Lehre möglich");
        } else {
            System.out.println("Empfehlung: Lehre noch zu jung");
        }

        // 3) Zustimmung der Erziehungsberechtigten
        if(alter < 18) {
            System.out.println("Zustimmung der Erziehungsberechtigen relevant");
        } else {
            System.out.println("Volle Eigenständigkeit");
        }
    }
}
