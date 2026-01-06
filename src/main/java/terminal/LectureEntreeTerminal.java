package terminal;

import moteur.LectureEntree;
import moteur.Joueur;
import moteur.Plateau;

import java.util.Scanner;

public class LectureEntreeTerminal implements LectureEntree {

    private final Scanner scanner;

    public LectureEntreeTerminal() {
        this.scanner = new Scanner(System.in);
    }

    /**
     * Demande au joueur d'entrer son coup.
     */
    @Override
    public String lireAction(Joueur joueur) {
        System.out.print("Joueur " + joueur.getNom() + ", entrez votre coup : ");
        String action = scanner.nextLine().trim();

        // Quitter le jeu
        if (action.equalsIgnoreCase("q")) {
            System.out.println("\nAu revoir !");
            fermer();
            System.exit(0);
        }

        return action;
    }

    /**
     * Demande la confirmation du coup.
     * Entrée vide = oui, autre = non
     */
    public boolean confirmerCoup() {
        System.out.print("Confirmez-vous votre coup ? (Entrée = oui / autre + Entrée = non) : ");
        String reponse = scanner.nextLine();
        return reponse.isEmpty();
    }

    /**
     * Vérifie que l'action n'est pas vide.
     * (La validation métier reste dans le moteur)
     */
    public boolean estValide(String action, Plateau plateau) {
        return action != null && !action.isEmpty();
    }

    /**
     * Ferme le scanner proprement.
     */
    public void fermer() {
        if (scanner != null) {
            scanner.close();
        }
    }
}
