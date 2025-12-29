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

    @Override
    public String lireAction(Joueur joueur) {
        System.out.print("Joueur " + joueur.getNom() + "  entrez votre coup : ");
        return scanner.nextLine().trim();
    }

    @Override
    public boolean estValide(String action, Plateau plateau) {
        // Ici tu peux mettre une vraie validation si tu veux
        // Pour le moment on accepte tout ce qui n'est pas vide
        return action != null && !action.isEmpty();
    }

    public void fermer() {
        if (scanner != null) {
            scanner.close();
        }
    }
}
