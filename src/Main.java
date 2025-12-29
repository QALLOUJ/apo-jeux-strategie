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
public class  Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Affichage affichage = new AffichageTerminal();
        LectureEntree lectureEntree = new LectureEntreeTerminal();

        // Afficher le menu
        affichage.afficherMessage("╔════════════════════════════════════════╗");
        affichage.afficherMessage("║   BIENVENUE AUX JEUX DE SOCIÉTÉ !      ║");
        affichage.afficherMessage("╚════════════════════════════════════════╝");
        affichage.afficherMessage("");
        affichage.afficherMessage("Choisissez un jeu :");
        affichage.afficherMessage("1. Tic-Tac-Toe");
        affichage.afficherMessage("2. Puissance-Quatre");
        affichage.afficherMessage("");

        // Lire le choix du jeu
        System.out.print("Votre choix (1 ou 2) : ");
        int choixJeu = 0;
        try {
            choixJeu = Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            affichage.afficherMessage("❌ Choix invalide !");
            scanner.close();
            return;
        }

        if (choixJeu != 1 && choixJeu != 2) {
            affichage.afficherMessage("❌ Choix invalide ! Veuillez entrer 1 ou 2.");
            scanner.close();
            return;
        }

        // Demander les noms des joueurs
        affichage.afficherMessage("");
        System.out.print("Nom du Joueur 1 : ");
        String nom1 = scanner.nextLine().trim();
        if (nom1.isEmpty()) nom1 = "Joueur 1";

        System.out.print("Nom du Joueur 2 : ");
        String nom2 = scanner.nextLine().trim();
        if (nom2.isEmpty()) nom2 = "Joueur 2";

        // Créer les joueurs
        Joueur joueur1 = new Joueur(nom1, 'X');
        Joueur joueur2 = new Joueur(nom2, 'O');

        // Lancer le jeu approprié
        MoteurDeJeu moteur = null;

        if (choixJeu == 1) {
            moteur = new MoteurTicTacToe(joueur1, joueur2, affichage, lectureEntree);
        } else {
            moteur = new MoteurPuissanceQuatre(joueur1, joueur2, affichage, lectureEntree);
        }

        // Démarrer la partie
        affichage.afficherMessage("");
        moteur.demarrerJeu();

        // Fermer les ressources
        if (lectureEntree instanceof LectureEntreeTerminal) {
            ((LectureEntreeTerminal) lectureEntree).fermer();
        }
        scanner.close();

        affichage.afficherMessage("");
        affichage.afficherMessage("Merci d'avoir joué ! À bientôt !");
    }
}