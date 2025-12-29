package terminal;

import moteur.Affichage;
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
        return action != null && !action.isEmpty();
    }

    public void fermer() {
        if (scanner != null) {
            scanner.close();
        }
    }
}
