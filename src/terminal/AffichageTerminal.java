package terminal;

import moteur.*;

/**
 * Implémentation de l'interface Affichage pour un affichage dans le terminal.
 * Cette classe utilise System.out pour afficher les informations du jeu
 * dans la console avec un formatage soigné et des éléments visuels (cadres, emojis).
 *
 * L'affichage terminal propose :
 * - Des cadres décoratifs pour structurer l'information
 * - Des emojis pour rendre l'affichage plus visuel
 * - Des séparateurs pour améliorer la lisibilité
 * - Des couleurs ANSI (optionnel, commenté dans le code)
 *
 * @author Ashley
 * @version 1.0
 */
public class AffichageTerminal implements Affichage {

    /**
     * Largeur des cadres d'affichage (en caractères).
     */
    private static final int LARGEUR_CADRE = 50;

    /**
     * Ligne horizontale pour les séparateurs.
     */
    private static final String LIGNE_SEPARATEUR = "═".repeat(LARGEUR_CADRE);

    /**
     * Ligne pour les cadres doubles.
     */
    private static final String LIGNE_DOUBLE = "════════════════════════════════════════════════";

    // ========== CODES COULEURS ANSI (optionnel) ==========

    // private static final String RESET = "\033[0m";
    // private static final String ROUGE = "\033[31m";
    // private static final String VERT = "\033[32m";
    // private static final String JAUNE = "\033[33m";
    // private static final String BLEU = "\033[34m";
    // private static final String MAGENTA = "\033[35m";
    // private static final String CYAN = "\033[36m";
    // private static final String GRAS = "\033[1m";


    @Override
    public void afficherPlateau(Plateau plateau) {
        System.out.println();
        System.out.println("┌" + "─".repeat(LARGEUR_CADRE - 2) + "┐");
        System.out.println("│" + centrer("PLATEAU DE JEU", LARGEUR_CADRE - 2) + "│");
        System.out.println("└" + "─".repeat(LARGEUR_CADRE - 2) + "┘");
        System.out.println();

        // Afficher le plateau (délégué au plateau lui-même)
        String representation = plateau.obtenirRepresentation();
        System.out.println(representation);
        System.out.println();
    }

    @Override
    public void afficherMessage(String message) {
        System.out.println(message);
    }

    @Override
    public void afficherGagnant(Joueur joueur, Plateau plateau) {
        System.out.println();
        System.out.println();

        // Cadre supérieur
        System.out.println("╔" + LIGNE_DOUBLE + "╗");
        System.out.println("║" + centrer("", LARGEUR_CADRE - 2) + "║");
        System.out.println("║" + centrer("🎉  VICTOIRE !  🎉", LARGEUR_CADRE - 2) + "║");
        System.out.println("║" + centrer("", LARGEUR_CADRE - 2) + "║");
        System.out.println("╠" + LIGNE_DOUBLE + "╣");

        // Informations du gagnant
        String messageGagnant = "Le joueur " + joueur.getNom() +
                " (" + joueur.getSymbole() + ") a gagné !";
        System.out.println("║" + centrer("", LARGEUR_CADRE - 2) + "║");
        System.out.println("║" + centrer(messageGagnant, LARGEUR_CADRE - 2) + "║");
        System.out.println("║" + centrer("", LARGEUR_CADRE - 2) + "║");

        // Cadre inférieur
        System.out.println("╚" + LIGNE_DOUBLE + "╝");
        System.out.println();

        // Afficher le plateau final avec la configuration gagnante
        System.out.println("Configuration finale :");
        System.out.println();
        String representation = plateau.obtenirRepresentation();
        System.out.println(representation);
        System.out.println();

        // Message de félicitations
        System.out.println("🏆 Félicitations " + joueur.getNom() + " ! 🏆");
        System.out.println();
    }

    @Override
    public void afficherPartieNulle() {
        System.out.println();
        System.out.println();

        // Cadre supérieur
        System.out.println("╔" + LIGNE_DOUBLE + "╗");
        System.out.println("║" + centrer("", LARGEUR_CADRE - 2) + "║");
        System.out.println("║" + centrer("⚖️  MATCH NUL !  ⚖️", LARGEUR_CADRE - 2) + "║");
        System.out.println("║" + centrer("", LARGEUR_CADRE - 2) + "║");
        System.out.println("╠" + LIGNE_DOUBLE + "╣");

        // Message
        System.out.println("║" + centrer("", LARGEUR_CADRE - 2) + "║");
        System.out.println("║" + centrer("Aucun joueur n'a gagné.", LARGEUR_CADRE - 2) + "║");
        System.out.println("║" + centrer("Le plateau est plein !", LARGEUR_CADRE - 2) + "║");
        System.out.println("║" + centrer("", LARGEUR_CADRE - 2) + "║");

        // Cadre inférieur
        System.out.println("╚" + LIGNE_DOUBLE + "╝");
        System.out.println();

        System.out.println("🤝 Bien joué à tous les deux ! 🤝");
        System.out.println();
    }

    @Override
    public void afficherTourJoueur(Joueur joueur) {
        System.out.println();
        System.out.println("╔" + LIGNE_DOUBLE + "╗");
        System.out.println("║" + centrer("TOUR DU JOUEUR", LARGEUR_CADRE - 2) + "║");
        System.out.println("╠" + LIGNE_DOUBLE + "╣");
        String infoJoueur = "➤  " + joueur.getNom() + " (" + joueur.getSymbole() + ")";
        System.out.println("║" + centrer(infoJoueur, LARGEUR_CADRE - 3) + "║");
        System.out.println("╚" + LIGNE_DOUBLE + "╝");
        System.out.println();
    }

    // ========== MÉTHODES UTILITAIRES ==========

    /**
     * Centre un texte dans une largeur donnée.
     * Ajoute des espaces à gauche et à droite pour centrer le texte.
     *
     * @param texte Le texte à centrer
     * @param largeur La largeur totale désirée
     * @return Le texte centré avec des espaces
     */
    private String centrer(String texte, int largeur) {
        if (texte.length() >= largeur) {
            return texte.substring(0, largeur);
        }

        int espacesTotal = largeur - texte.length();
        int espacesGauche = espacesTotal / 2;
        int espacesDroite = espacesTotal - espacesGauche;

        return " ".repeat(espacesGauche) + texte + " ".repeat(espacesDroite);
    }

    /**
     * Affiche un séparateur visuel.
     * Utile pour séparer différentes sections de l'affichage.
     */
    public void afficherSeparateur() {
        System.out.println("─".repeat(LARGEUR_CADRE));
    }

    /**
     * Efface le terminal (optionnel).
     * Fonctionne sur la plupart des systèmes Unix/Linux.
     * Sur Windows, utilisez "cls" au lieu de "clear".
     */
    public void effacerEcran() {
        try {
            // Pour Unix/Linux/Mac
            System.out.print("\033[H\033[2J");
            System.out.flush();

            // Alternative pour Windows (décommentez si nécessaire)
            // new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
        } catch (Exception e) {
            // Si l'effacement échoue, on continue sans effacer
            System.out.println("\n\n\n");
        }
    }

    /**
     * Affiche un message d'erreur formaté.
     *
     * @param message Le message d'erreur à afficher
     */
    public void afficherErreur(String message) {
        System.out.println();
        System.out.println("╔" + LIGNE_DOUBLE + "╗");
        System.out.println("║" + centrer("❌ ERREUR", LARGEUR_CADRE - 2) + "║");
        System.out.println("╠" + LIGNE_DOUBLE + "╣");
        System.out.println("║" + centrer("", LARGEUR_CADRE - 2) + "║");
        System.out.println("║" + centrer(message, LARGEUR_CADRE - 2) + "║");
        System.out.println("║" + centrer("", LARGEUR_CADRE - 2) + "║");
        System.out.println("╚" + LIGNE_DOUBLE + "╝");
        System.out.println();
    }

    /**
     * Affiche un message de succès formaté.
     *
     * @param message Le message de succès à afficher
     */
    public void afficherSucces(String message) {
        System.out.println("✓ " + message);
    }

    /**
     * Affiche un titre de section.
     *
     * @param titre Le titre à afficher
     */
    public void afficherTitre(String titre) {
        System.out.println();
        System.out.println("╔" + LIGNE_DOUBLE + "╗");
        System.out.println("║" + centrer(titre.toUpperCase(), LARGEUR_CADRE - 2) + "║");
        System.out.println("╚" + LIGNE_DOUBLE + "╝");
        System.out.println();
    }

    /**
     * Affiche un message d'aide ou d'information.
     *
     * @param message Le message d'aide
     */
    public void afficherAide(String message) {
        System.out.println("ℹ️  " + message);
    }
    /**
     * Affiche un aperçu du plateau avec le pion temporaire en évidence.
     * Utilisé pour la confirmation de coup.
     *
     * @param plateau Le plateau du jeu
     * @param position La position choisie
     * @param symbole Le symbole du joueur ('X' ou 'O')
     */
    public void afficherAperçuCoup(Plateau plateau, Position position, char symbole) {
        System.out.println();
        System.out.println(" Aperçu du coup proposé :");
        System.out.println("┌" + "─".repeat(LARGEUR_CADRE - 2) + "┐");
        System.out.println("│" + centrer("PLATEAU DE JEU", LARGEUR_CADRE - 2) + "│");
        System.out.println("└" + "─".repeat(LARGEUR_CADRE - 2) + "┘");
        System.out.println();

        // Afficher le plateau avec le pion temporaire en évidence
        if (plateau instanceof tictactoe.PlateauTicTacToe) {
            afficherAperçuTicTacToe((tictactoe.PlateauTicTacToe) plateau, position, symbole);
        } else if (plateau instanceof puissancequatre.PlateauPuissanceQuatre) {
            afficherAperçuPuissanceQuatre((puissancequatre.PlateauPuissanceQuatre) plateau, position, symbole);
        }

        System.out.println();
    }

    /**
     * Affiche l'aperçu pour Tic-Tac-Toe avec le pion temporaire entouré de > <
     */
    private void afficherAperçuTicTacToe(tictactoe.PlateauTicTacToe plateau, Position position, char symbole) {
        tictactoe.PositionTicTacToe pos = (tictactoe.PositionTicTacToe) position;
        int numPos = pos.getNumPosition();

        char[][] grille = plateau.getGrille();

        for (int i = 0; i < 3; i++) {
            System.out.print("| ");
            for (int j = 0; j < 3; j++) {
                char c = grille[i][j];
                int num = i * 3 + j + 1;

                if (num == numPos) {
                    // C'est la position choisie : afficher avec > <
                    System.out.print(">" + symbole + "< ");
                } else if (c == ' ') {
                    System.out.print(num + " ");
                } else {
                    System.out.print(c + " ");
                }
            }
            System.out.println("|");
        }
    }

    private void afficherAperçuPuissanceQuatre(puissancequatre.PlateauPuissanceQuatre plateau, Position position, char symbole) {
        puissancequatre.PositionPuissanceQuatre pos = (puissancequatre.PositionPuissanceQuatre) position;
        int colonne = pos.getColonne();

        char[][] grille = plateau.getGrille();

        for (int i = 0; i < 6; i++) {
            System.out.print("| ");
            for (int j = 0; j < 7; j++) {
                char c = grille[i][j];

                if (j + 1 == colonne && c == ' ') {
                    // C'est la colonne choisie et elle est vide : afficher temporairement
                    System.out.print("(" + symbole + ") ");
                } else if (c == ' ') {
                    System.out.print("  ");
                } else {
                    System.out.print(c + " ");
                }
            }
            System.out.println("|");
        }

        System.out.print("| ");
        for (int j = 1; j <= 7; j++) {
            System.out.print(j + " ");
        }
        System.out.println("|");
    }

    public void afficherMessageFin() {
        afficherMessage("");
        afficherMessage("Merci d'avoir joué ! À bientôt !");
    }

    public void afficherErreurChoixInvalide() {
        afficherMessage("❌ Choix invalide ! Veuillez entrer 1 ou 2.");
    }

    public void afficherMenuPrincipal() {
        afficherMessage("╔════════════════════════════════════════╗");
        afficherMessage("║   BIENVENUE AUX JEUX DE SOCIÉTÉ !      ║");
        afficherMessage("╚════════════════════════════════════════╝");
        afficherMessage("");
        afficherMessage("Choisissez un jeu :");
        afficherMessage("1. Tic-Tac-Toe");
        afficherMessage("2. Puissance-Quatre");
        afficherMessage("");
    }
}
