import moteur.*;
import terminal.AffichageTerminal;
import terminal.LectureEntreeTerminal;

import tictactoe.MoteurTicTacToe;
import puissancequatre.MoteurPuissanceQuatre;
import tictactoe3d.MoteurTicTacToe3D;

import tictactoe.StrategicIATicTacToe;
import puissancequatre.StrategicIAPuissanceQuatre;

import java.util.Scanner;

public class Main {

    private static int lireChoix(Scanner scanner, Affichage affichage, String message) {
        System.out.print(message);
        try {
            return Integer.parseInt(scanner.nextLine().trim());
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
            int choixJeu,
            Joueur j1,
            Joueur j2,
            Affichage affichage,
            LectureEntree lectureEntree
    ) {
        if (choixJeu == 1)
            return new MoteurTicTacToe(j1, j2, affichage, lectureEntree);
        else if (choixJeu == 2)
            return new MoteurPuissanceQuatre(j1, j2, affichage, lectureEntree);
        else
            return new MoteurTicTacToe3D(j1, j2, affichage, lectureEntree);
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        AffichageTerminal affichage = new AffichageTerminal();
        LectureEntreeTerminal lectureEntree = new LectureEntreeTerminal();

        // ===== MENU =====
        System.out.println("===== MENU =====");
        System.out.println("1. TicTacToe");
        System.out.println("2. Puissance 4");
        System.out.println("3. TicTacToe 3D");
        int choixJeu = lireChoix(scanner, affichage, "Votre choix (1 / 2 / 3) : ");

        if (choixJeu != 1 && choixJeu != 2 && choixJeu != 3)
            return;

        String nomJeu = (choixJeu == 1) ? "TicTacToe"
                : (choixJeu == 2) ? "PuissanceQuatre"
                : "TicTacToe3D";

        Sauvegarde.definirFichierSauvegarde(nomJeu);

        // ===== TENTATIVE DE CHARGEMENT =====
        MoteurDeJeu moteur = null;

        if (Sauvegarde.sauvegardeExiste()) {
            System.out.println("\n💾 Sauvegarde détectée !");
            System.out.print("Voulez-vous reprendre la partie ? (o/n) : ");
            String rep = scanner.nextLine().trim();

            if (rep.equalsIgnoreCase("o")) {
                moteur = Sauvegarde.charger();

                if (moteur != null) {
                    moteur.reconnecterInterfaces(affichage, lectureEntree);
                    System.out.println("✅ Interfaces reconnectées !");
                } else {
                    System.out.println("⚠️ Erreur de chargement, nouvelle partie...");
                }
            }
        }

        // ===== AUCUNE SAUVEGARDE → NOUVELLE PARTIE =====
        if (moteur == null) {

            System.out.println("\nMode de jeu :");
            System.out.println("1. Joueur vs Joueur");
            System.out.println("2. Joueur vs IA");

            int mode = lireChoix(scanner, affichage, "Votre choix (1 ou 2) : ");
            if (mode != 1 && mode != 2) return;

            Joueur joueur1, joueur2;

            if (mode == 1) {
                String nom1 = lireNomJoueur(scanner, 1);
                String nom2 = lireNomJoueur(scanner, 2);

                joueur1 = new JoueurHumain(nom1, 'X', lectureEntree);
                joueur2 = new JoueurHumain(nom2, 'O', lectureEntree);

            } else {

                String nom1 = lireNomJoueur(scanner, 1);
                joueur1 = new JoueurHumain(nom1, 'X', lectureEntree);

                if (choixJeu == 1)
                    joueur2 = new JoueurIA("IA", 'O', new StrategicIATicTacToe());
                else if (choixJeu == 2)
                    joueur2 = new JoueurIA("IA", 'O', new StrategicIAPuissanceQuatre());
                else
                    joueur2 = new JoueurIA("IA", 'O', null); // si pas d'IA 3D
            }

            moteur = creerMoteur(choixJeu, joueur1, joueur2, affichage, lectureEntree);
        }

        // ===== LANCEMENT =====
        System.out.println();

        if (moteur.obtenirEtatJeu() != null)
            moteur.reprendrePartie();
        else
            moteur.demarrerJeu();

        lectureEntree.fermer();
        scanner.close();
        affichage.afficherMessageFin();
    }
}
