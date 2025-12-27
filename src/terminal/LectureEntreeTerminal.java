package terminal;

import moteur.LectureEntree;
import java.util.Scanner;

/**
 * Implémentation concrète de LectureEntree pour le mode terminal.
 *
 * Cette classe lit les actions des joueurs depuis le clavier en utilisant Scanner.
 */
public class LectureEntreeTerminal implements LectureEntree {

    private final Scanner scanner;

    /**
     * Constructeur de la lecture d'entrée terminal.
     * Initialise le Scanner pour lire les entrées standard.
     */
    public LectureEntreeTerminal() {
        this.scanner = new Scanner(System.in);
    }

    @Override
    public String lireAction() {
        System.out.print("Entrez votre coup : ");
        return scanner.nextLine().trim();
    }

    /**
     * Ferme les ressources utilisées par le Scanner.
     * À appeler à la fin du programme.
     */
    public void fermer() {
        if (scanner != null) {
            scanner.close();
        }
    }
}