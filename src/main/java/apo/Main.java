package apo;

import moteur.*;
import puissancequatre.MoteurPuissanceQuatre;
import puissancequatre.StrategicIAPuissanceQuatre;
import terminal.AffichageTerminal;
import terminal.LectureEntreeTerminal;
import tictactoe.MoteurTicTacToe;
import tictactoe.StrategicIATicTacToe;
import tictactoe3d.MoteurTicTacToe3D;
import tictactoe3d.StrategicIA3D;

public class Main {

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

        AffichageTerminal affichage = new AffichageTerminal();
        LectureEntreeTerminal lectureEntree = new LectureEntreeTerminal();

        // ===== CHOIX DU JEU =====
        int choixJeu;
        do {
            choixJeu = affichage.afficherMenuJeux();
        } while (choixJeu != 1 && choixJeu != 2 && choixJeu != 3);

        String nomJeu = (choixJeu == 1) ? "TicTacToe"
                : (choixJeu == 2) ? "PuissanceQuatre"
                : "TicTacToe3D";

        Sauvegarde.definirFichierSauvegarde(nomJeu);

        // ===== TENTATIVE DE CHARGEMENT =====
        MoteurDeJeu moteur = null;

        if (Sauvegarde.sauvegardeExiste()) {
            if (affichage.demanderRepriseSauvegarde()) {
                moteur = Sauvegarde.charger();

                if (moteur != null) {
                    moteur.reconnecterInterfaces(affichage, lectureEntree);
                    affichage.afficherMessage("Interfaces reconnectées !");
                } else {
                    affichage.afficherMessage("⚠Erreur de chargement, nouvelle partie...");
                }
            }
        }

        // ===== NOUVELLE PARTIE =====
        if (moteur == null) {

            int mode;
            do {
                mode = affichage.afficherMenuMode();
            } while (mode != 1 && mode != 2);

            Joueur joueur1, joueur2;

            if (mode == 1) {
                String nom1 = affichage.demanderNomJoueur(1);
                String nom2 = affichage.demanderNomJoueur(2);

                joueur1 = new JoueurHumain(nom1, 'X', lectureEntree);
                joueur2 = new JoueurHumain(nom2, 'O', lectureEntree);

            } else {
                String nom1 = affichage.demanderNomJoueur(1);
                joueur1 = new JoueurHumain(nom1, 'X', lectureEntree);

                if (choixJeu == 1)
                    joueur2 = new JoueurIA("IA", 'O', new StrategicIATicTacToe());
                else if (choixJeu == 2)
                    joueur2 = new JoueurIA("IA", 'O', new StrategicIAPuissanceQuatre());
                else
                    joueur2 = new JoueurIA("IA", 'O', new StrategicIA3D());
            }

            moteur = creerMoteur(choixJeu, joueur1, joueur2, affichage, lectureEntree);
        }

        // ===== LANCEMENT =====
        affichage.afficherMessage("");

        if (moteur.obtenirEtatJeu() != null)
            moteur.reprendrePartie();
        else
            moteur.demarrerJeu();

        affichage.fermer();
        lectureEntree.fermer();
        affichage.afficherMessageFin();
    }
}