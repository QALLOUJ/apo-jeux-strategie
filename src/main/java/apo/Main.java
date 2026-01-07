package apo;

import moteur.*;
import terminal.*;
import tictactoe.*;
import puissancequatre.*;
import tictactoe3d.*;
import reseau.*;

public class Main {

    private static MoteurDeJeu creerMoteur(
            int choixJeu,
            Joueur j1,
            Joueur j2,
            Affichage affichage,
            LectureEntree lectureEntree
    ) {
        return switch (choixJeu) {
            case 1 -> new MoteurTicTacToe(j1, j2, affichage, lectureEntree);
            case 2 -> new MoteurPuissanceQuatre(j1, j2, affichage, lectureEntree);
            default -> new MoteurTicTacToe3D(j1, j2, affichage, lectureEntree);
        };
    }

    public static void main(String[] args) {

        // ===== INTERFACES =====
        AffichageTerminal affichage = new AffichageTerminal();
        LectureEntreeTerminal lectureEntree = new LectureEntreeTerminal();

        // ===== CHOIX DU JEU =====
        int choixJeu;
        do {
            choixJeu = affichage.afficherMenuJeux();
        } while (choixJeu < 1 || choixJeu > 3);

        // ===== DÉFINITION DU FICHIER DE SAUVEGARDE =====
        switch (choixJeu) {
            case 1 -> Sauvegarde.definirFichierSauvegarde("TicTacToe");
            case 2 -> Sauvegarde.definirFichierSauvegarde("Puissance4");
            case 3 -> Sauvegarde.definirFichierSauvegarde("TicTacToe3D");
        }

        // ===== PROPOSITION DE REPRISE =====
        if (Sauvegarde.sauvegardeExiste()) {
            boolean reprendre = affichage.demanderRepriseSauvegarde();
            if (reprendre) {
                MoteurDeJeu moteurCharge = Sauvegarde.charger();
                if (moteurCharge != null) {

                    moteurCharge.reconnecterInterfaces(affichage, lectureEntree);


                    moteurCharge.reprendrePartie();

                    affichage.fermer();
                    lectureEntree.fermer();
                    return;
                }
            }
        }

        // ===== CHOIX DU MODE =====
        int mode;
        do {
            mode = affichage.afficherMenuMode();
        } while (mode < 1 || mode > 3);

        Joueur joueur1 = null;
        Joueur joueur2 = null;

        // ===== MODE LOCAL =====
        if (mode == 1) {
            String nom1 = affichage.demanderNomJoueur(1);
            String nom2 = affichage.demanderNomJoueur(2);
            joueur1 = new JoueurHumain(nom1, 'X', lectureEntree);
            joueur2 = new JoueurHumain(nom2, 'O', lectureEntree);
        }

        // ===== MODE IA =====
        else if (mode == 2) {
            String nom1 = affichage.demanderNomJoueur(1);
            joueur1 = new JoueurHumain(nom1, 'X', lectureEntree);

            if (choixJeu == 1)
                joueur2 = new JoueurIA("IA", 'O', new StrategicIATicTacToe());
            else if (choixJeu == 2)
                joueur2 = new JoueurIA("IA", 'O', new StrategicIAPuissanceQuatre());
            else
                joueur2 = new JoueurIA("IA", 'O', new StrategicIA3D());
        }

        // ===== MODE RÉSEAU =====
        else {
            int choixReseau;
            do {
                choixReseau = affichage.afficherMenuReseau();
            } while (choixReseau != 1 && choixReseau != 2);

            if (choixReseau == 1) {
                affichage.afficherMessage(" Vous êtes le SERVEUR");
                ServeurJeu serveur = new ServeurJeu(5000);
                serveur.demarrer();
                affichage.afficherMessage(" En attente d'un client...");
                serveur.attendreConnexion();

                joueur1 = new JoueurHumain("Serveur", 'X', lectureEntree);
                joueur2 = new JoueurHumain("Client", 'O', lectureEntree);
            } else {
                affichage.afficherMessage(" Vous êtes le CLIENT");
                ClientJeu client = new ClientJeu("localhost", 5000);
                client.seConnecter();

                joueur1 = new JoueurHumain("Client", 'X', lectureEntree);
                joueur2 = new JoueurHumain("Serveur", 'O', lectureEntree);
            }
        }

        // ===== NOUVELLE PARTIE =====
        MoteurDeJeu moteur = creerMoteur(
                choixJeu,
                joueur1,
                joueur2,
                affichage,
                lectureEntree
        );

        moteur.demarrerJeu();

        affichage.fermer();
        lectureEntree.fermer();
    }
}
