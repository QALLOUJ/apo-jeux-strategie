package terminal;

import moteur.LectureEntree;
import moteur.Joueur;
import moteur.Plateau;

import java.util.Scanner;

/**
 * Implémentation de LectureEntree pour le mode terminal.
 * Lit les actions saisies au clavier.
 */
public class LectureEntreeTerminal implements LectureEntree {

    private final Scanner scanner;

    /**
     * Constructeur : initialise le scanner.
     */
    public LectureEntreeTerminal() {
        this.scanner = new Scanner(System.in);
    }

    /**
     * Lit l'action d'un joueur depuis le terminal.
     *
     * @param joueur le joueur qui doit jouer
     * @return la chaîne saisie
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

        // Si plus tard vous voulez gérer la sauvegarde :
        // if (action.equalsIgnoreCase("save")) return action;

        return action;
    }

    /**
     * Vérifie si l'action saisie n'est pas vide.
     */
    @Override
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
