import moteur.Joueur;
import moteur.Affichage;
import moteur.LectureEntree;
import moteur.MoteurDeJeu;
import terminal.AffichageTerminal;
import terminal.LectureEntreeTerminal;
import tictactoe.MoteurTicTacToe;
import puissancequatre.MoteurPuissanceQuatre;
import java.util.Scanner;

/**
 * Classe principale qui lance le programme de jeu.
 *
 * Permet de choisir entre Tic-Tac-Toe et Puissance-Quatre,
 * crée les joueurs et démarre la partie.
 */
public class Main {

    private static int lireChoixJeu(Scanner scanner, Affichage affichage) {
        System.out.print("Votre choix (1 ou 2) : ");

        // Vérifier si l'utilisateur veut quitter
        String input = scanner.nextLine().trim();
        if (input.equalsIgnoreCase("q")) {
            System.out.println("Au revoir !");
            scanner.close();
            System.exit(0);
        }

        try {
            int choix = Integer.parseInt(input);
            if (choix != 1 && choix != 2) {
                affichage.afficherErreurChoixInvalide();
                return -1;
            }
            return choix;
        } catch (NumberFormatException e) {
            affichage.afficherErreurChoixInvalide();
            return -1;
        }
    }

    private static String lireNomJoueur(Scanner scanner, Affichage affichage, int numero) {
        affichage.afficherMessage("");
        System.out.print("Nom du Joueur " + numero + " : ");
        String nom = scanner.nextLine().trim();

        // Vérifier si l'utilisateur veut quitter
        if (nom.equalsIgnoreCase("q")) {
            System.out.println("Au revoir !");
            scanner.close();
            System.exit(0);  // Arrête le programme
        }

        return nom.isEmpty() ? "Joueur " + numero : nom;
    }

    private static MoteurDeJeu creerMoteur(int choix, Joueur j1, Joueur j2,
                                           Affichage affichage, LectureEntree lectureEntree) {
        if (choix == 1) {
            return new MoteurTicTacToe(j1, j2, affichage, lectureEntree);
        } else {
            return new MoteurPuissanceQuatre(j1, j2, affichage, lectureEntree);
        }
    }

    private static void fermerRessources(LectureEntree lectureEntree, Scanner scanner) {
        if (lectureEntree instanceof LectureEntreeTerminal) {
            ((LectureEntreeTerminal) lectureEntree).fermer();
        }
        scanner.close();
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Affichage affichage = new AffichageTerminal();
        LectureEntree lectureEntree = new LectureEntreeTerminal();

        // Afficher le menu et obtenir le choix
        affichage.afficherMenuPrincipal();
        int choixJeu = lireChoixJeu(scanner, affichage);

        if (choixJeu == -1) {
            scanner.close();
            return;
        }

        // Demander les noms des joueurs
        String nom1 = lireNomJoueur(scanner, affichage, 1);
        String nom2 = lireNomJoueur(scanner, affichage, 2);

        // Créer les joueurs
        Joueur joueur1 = new Joueur(nom1, 'X');
        Joueur joueur2 = new Joueur(nom2, 'O');

        // Lancer le jeu approprié
        MoteurDeJeu moteur = creerMoteur(choixJeu, joueur1, joueur2, affichage, lectureEntree);

        // Démarrer la partie
        affichage.afficherMessage("");
        moteur.demarrerJeu();

        // Fermer les ressources
        fermerRessources(lectureEntree, scanner);
        affichage.afficherMessageFin();
    }
}