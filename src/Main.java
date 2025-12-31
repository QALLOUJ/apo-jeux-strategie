import moteur.Joueur;
import moteur.Affichage;
import moteur.LectureEntree;
import moteur.MoteurDeJeu;
import terminal.AffichageTerminal;
import terminal.LectureEntreeTerminal;
import tictactoe.MoteurTicTacToe;
import puissancequatre.MoteurPuissanceQuatre;
import java.util.Scanner;
import moteur.JoueurHumain;
import moteur.JoueurIA;
import tictactoe.StrategicIATicTacToe;
import puissancequatre.StrategicIAPuissanceQuatre;

/**
 * Classe principale qui lance le programme de jeu.
 */
public class Main {

    private static int lireChoix(Scanner scanner, Affichage affichage, String message) {
        System.out.print(message);
        try {
            int choix = Integer.parseInt(scanner.nextLine().trim());
            return choix;
        } catch (NumberFormatException e) {
            affichage.afficherErreurChoixInvalide();
            return -1;
        }
    }

    private static String lireNomJoueur(Scanner scanner, int numero) {
        System.out.print("Nom du Joueur " + numero + " : ");
        String nom = scanner.nextLine().trim();
        return nom.isEmpty() ? "Joueur " + numero : nom;
    }

    private static MoteurDeJeu creerMoteur(
            int choixJeu, Joueur j1, Joueur j2,
            Affichage affichage, LectureEntree lectureEntree) {

        if (choixJeu == 1) {
            return new MoteurTicTacToe(j1, j2, affichage, lectureEntree);
        } else {
            return new MoteurPuissanceQuatre(j1, j2, affichage, lectureEntree);
        }
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Affichage affichage = new AffichageTerminal();
        LectureEntree lectureEntree = new LectureEntreeTerminal();

        // ===== MENU PRINCIPAL =====
        affichage.afficherMenuPrincipal();
        int choixJeu = lireChoix(scanner, affichage, "Votre choix (1 ou 2) : ");
        if (choixJeu != 1 && choixJeu != 2) return;

        // ===== CHOIX DU MODE =====
        affichage.afficherMessage("");
        affichage.afficherMessage("Mode de jeu :");
        affichage.afficherMessage("1. Joueur contre Joueur");
        affichage.afficherMessage("2. Joueur contre IA");

        int mode = lireChoix(scanner, affichage, "Votre choix (1 ou 2) : ");
        if (mode != 1 && mode != 2) return;

        Joueur joueur1;
        Joueur joueur2;

        // ===== JOUEUR VS JOUEUR =====
        if (mode == 1) {
            String nom1 = lireNomJoueur(scanner, 1);
            String nom2 = lireNomJoueur(scanner, 2);

            joueur1 = new JoueurHumain(nom1, 'X', lectureEntree);
            joueur2 = new JoueurHumain(nom2, 'O', lectureEntree);
        }
        // ===== JOUEUR VS IA =====
        else {
            String nom1 = lireNomJoueur(scanner, 1);
            joueur1 = new JoueurHumain(nom1, 'X', lectureEntree);

            if (choixJeu == 1) {
                joueur2 = new JoueurIA("IA", 'O', new StrategicIATicTacToe());
            } else {
                joueur2 = new JoueurIA("IA", 'O', new StrategicIAPuissanceQuatre());
            }
        }

        // ===== LANCEMENT DU JEU =====
        MoteurDeJeu moteur = creerMoteur(
                choixJeu, joueur1, joueur2, affichage, lectureEntree);

        affichage.afficherMessage("");
        moteur.demarrerJeu();

        // ===== FERMETURE =====
        ((LectureEntreeTerminal) lectureEntree).fermer();
        scanner.close();
        affichage.afficherMessageFin();
    }
}
