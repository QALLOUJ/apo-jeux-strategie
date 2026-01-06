package apo;

import moteur.*;
import terminal.*;
import tictactoe.*;
import puissancequatre.*;
import tictactoe3d.*;
import reseau.*;

/**
 * Classe principale du projet APO
 * Gère le lancement du jeu et la sélection des modes :
 * - Mode Local (2 joueurs humains sur la même machine)
 * - Mode IA (1 joueur humain contre l'ordinateur)
 * - Mode Distant (2 joueurs sur des machines différentes via réseau)
 */
public class Main {

    /**
     * Méthode factory pour créer le moteur de jeu approprié
     * selon le type de jeu choisi par l'utilisateur
     *
     * @param choixJeu      1=TicTacToe, 2=PuissanceQuatre, 3=TicTacToe3D
     * @param j1            Premier joueur
     * @param j2            Deuxième joueur
     * @param affichage     Interface d'affichage (terminal)
     * @param lectureEntree Interface de lecture des entrées utilisateur
     * @return              Instance du moteur de jeu correspondant
     */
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

    /**
     * Point d'entrée du programme
     * Gère le flux complet : sélection du jeu → mode → création joueurs → lancement
     */
    public static void main(String[] args) {

        // ===== INITIALISATION DES INTERFACES =====
        // Création de l'affichage terminal et de la lecture d'entrées
        AffichageTerminal affichage = new AffichageTerminal();
        LectureEntreeTerminal lectureEntree = new LectureEntreeTerminal();

        // ===== CHOIX DU JEU =====
        // L'utilisateur choisit parmi : TicTacToe (1), PuissanceQuatre (2), TicTacToe3D (3)
        int choixJeu;
        do {
            choixJeu = affichage.afficherMenuJeux();
        } while (choixJeu < 1 || choixJeu > 3); // Validation de l'entrée (entre 1 et 3)

        // ===== CHOIX DU MODE DE JEU =====
        // L'utilisateur choisit parmi : Local (1), IA (2), Distant (3)
        int mode;
        do {
            mode = affichage.afficherMenuMode();
        } while (mode < 1 || mode > 3); // Validation de l'entrée (entre 1 et 3)

        // Variables pour stocker les deux joueurs
        Joueur joueur1 = null;
        Joueur joueur2 = null;

        // =======================
        // MODE LOCAL
        // =======================
        // Deux joueurs humains jouent sur la même machine
        // Ils partagent le même terminal et se passent le clavier
        if (mode == 1) {
            // Demander les noms des deux joueurs
            String nom1 = affichage.demanderNomJoueur(1);
            String nom2 = affichage.demanderNomJoueur(2);

            // Créer deux joueurs humains avec la même interface de lecture (terminal)
            // Joueur 1 utilise le symbole 'X', Joueur 2 utilise 'O'
            joueur1 = new JoueurHumain(nom1, 'X', lectureEntree);
            joueur2 = new JoueurHumain(nom2, 'O', lectureEntree);
        }

        // =======================
        // MODE IA
        // =======================
        // Un joueur humain affronte l'ordinateur
        else if (mode == 2) {
            // Créer le joueur humain (symbole 'X', joue en premier)
            String nom1 = affichage.demanderNomJoueur(1);
            joueur1 = new JoueurHumain(nom1, 'X', lectureEntree);

            // Créer le joueur IA approprié selon le jeu choisi
            // Chaque jeu a sa propre stratégie d'IA
            if (choixJeu == 1)
                joueur2 = new JoueurIA("IA", 'O', new StrategicIATicTacToe());
            else if (choixJeu == 2)
                joueur2 = new JoueurIA("IA", 'O', new StrategicIAPuissanceQuatre());
            else
                joueur2 = new JoueurIA("IA", 'O', new StrategicIA3D());
        }

        // =======================
        // MODE DISTANT (RÉSEAU)
        // =======================
        // Deux joueurs sur des machines différentes communiquent via le réseau
        else {
            // Demander si l'utilisateur veut être Serveur (1) ou Client (2)
            int choixReseau;
            do {
                choixReseau = affichage.afficherMenuReseau();
            } while (choixReseau != 1 && choixReseau != 2); // Validation stricte : 1 ou 2

            // --- OPTION 1 : MODE SERVEUR (HÔTE) ---
            // Ce joueur héberge la partie et attend qu'un client se connecte
            if (choixReseau == 1) {
                affichage.afficherMessage(" Vous êtes le SERVEUR");

                // Créer un serveur sur le port 5000
                ServeurJeu serveur = new ServeurJeu(5000);
                serveur.demarrer(); // Ouvre le ServerSocket

                affichage.afficherMessage(" En attente d'un client...");
                serveur.attendreConnexion(); // Bloque jusqu'à la connexion d'un client

                // Une fois connecté, créer les joueurs
                // Le serveur joue en premier (symbole 'X')
                // Le client joue en second (symbole 'O')
                joueur1 = new JoueurHumain("Serveur", 'X', lectureEntree);
                joueur2 = new JoueurHumain("Client", 'O', lectureEntree);


            }
            // --- OPTION 2 : MODE CLIENT ---
            // Ce joueur se connecte à un serveur existant
            else {
                affichage.afficherMessage(" Vous êtes le CLIENT");

                // Se connecter au serveur (ici sur localhost, port 5000)
                // En production : demander l'IP du serveur à l'utilisateur
                ClientJeu client = new ClientJeu("localhost", 5000);
                client.seConnecter(); // Établit la connexion avec le serveur

                // Le client joue en premier localement mais est joueur2 dans la logique globale
                // (car le serveur est joueur1)
                joueur1 = new JoueurHumain("Client", 'X', lectureEntree);
                joueur2 = new JoueurHumain("Serveur", 'O', lectureEntree);



            }
        }

        // ===== CRÉATION DU MOTEUR DE JEU =====
        // Instancie le moteur approprié avec les joueurs créés selon le mode
        // Le moteur est le même pour tous les modes (Local, IA, Distant)
        // C'est le type de LectureEntree qui change la source des coups
        MoteurDeJeu moteur = creerMoteur(
                choixJeu,
                joueur1,
                joueur2,
                affichage,
                lectureEntree
        );

        // ===== LANCEMENT DE LA PARTIE =====
        // Démarre la boucle de jeu principale
        // Le moteur gère l'alternance des tours et la vérification de fin de partie
        moteur.demarrerJeu();

        // ===== NETTOYAGE ET FERMETURE =====

        affichage.fermer();
        lectureEntree.fermer();


    }
}