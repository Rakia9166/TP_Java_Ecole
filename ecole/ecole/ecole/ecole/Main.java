package ecole;

public class Main {
    public static void main(String[] args) {
        Etudiant e1 = new Etudiant("Ali", "Ahmed", "ali@gmail.com", "E001");
        Etudiant e2 = new Etudiant("Sara", "Mohamed", "sara@gmail.com", "E002");

        Enseignant p1 = new Enseignant("Amine", "Ben Ali", "amine@gmail.com", "Informatique", 20);
        Enseignant p2 = new Enseignant("Nour", "Trabelsi", "nour@gmail.com", "Mathematiques", 15);

        e1.ajouterNote(15);
        e1.ajouterNote(17);
        e2.ajouterNote(12);
        e2.ajouterNote(14);

        Personne[] personnes = {e1, e2, p1, p2};

        for (Personne p : personnes) {
            System.out.println("--------------------");
            p.afficherInfos();
        }
    }
}
