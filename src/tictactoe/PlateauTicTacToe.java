package tictactoe;

import moteur.Plateau;
import moteur.Position;
import java.util.ArrayList;
import java.util.List;

/**
 * Implémentation concrète du plateau pour le jeu du tic-tac-toe.
 *
 * Le plateau est une grille 3x3 où les joueurs placent leurs pions.
 * Les positions sont représentées par les chiffres 1 à 9 :
 * | 1 2 3 |
 * | 4 5 6 |
 * | 7 8 9 |
 */
public class PlateauTicTacToe implements Plateau {

    private static final int TAILLE = 3;
    private static final int GAGNANT_ALIGNEMENT = 3;

    private char[][] grille;
    private int taille;

    /**
     * Constructeur du plateau tic-tac-toe.
     * Initialise une grille 3x3 vide.
     */
    public PlateauTicTacToe() {
        this.taille = TAILLE;
        this.grille = new char[taille][taille];
        reinitialiser();
    }

    @Override
    public boolean estVide(Position position) {
        PositionTicTacToe pos = (PositionTicTacToe) position;
        int numPosition = pos.getNumPosition();

        // Vérifier que la position est entre 1 et 9
        if (numPosition < 1 || numPosition > taille * taille) {
            return false;
        }

        int ligne = (numPosition - 1) / taille;
        int colonne = (numPosition - 1) % taille;

        return grille[ligne][colonne] == ' ';
    }

    @Override
    public void placerPion(Position position, char symboleJoueur) {
        if (!estVide(position)) {
            throw new IllegalArgumentException("Position invalide : " + position);
        }

        PositionTicTacToe pos = (PositionTicTacToe) position;
        int numPosition = pos.getNumPosition();

        int ligne = (numPosition - 1) / taille;
        int colonne = (numPosition - 1) % taille;

        grille[ligne][colonne] = symboleJoueur;
    }

    @Override
    public boolean estPlein() {
        for (int i = 0; i < taille; i++) {
            for (int j = 0; j < taille; j++) {
                if (grille[i][j] == ' ') {
                    return false;
                }
            }
        }
        return true;
    }

    @Override
    public String obtenirRepresentation() {
        StringBuilder sb = new StringBuilder();
        sb.append("| ");

        for (int i = 0; i < taille; i++) {
            for (int j = 0; j < taille; j++) {
                char cellule = grille[i][j];

                if (cellule == ' ') {
                    // Afficher le numéro de la case (1-9)
                    int position = i * taille + j + 1;
                    sb.append(position);
                } else {
                    // Afficher le symbole du joueur
                    sb.append(cellule);
                }

                sb.append(" ");
            }
            sb.append("|\n| ");
        }

        // Retirer le dernier "| " et newline
        sb.setLength(sb.length() - 3);
        sb.append(" |");

        return sb.toString();
    }

    /**
     * Vérifie s'il y a une victoire pour un symbole donné.
     * Retourne la liste des positions formant l'alignement gagnant.
     *
     * @param symbole Le symbole à vérifier ('X' ou 'O')
     * @return Une liste contenant les positions de l'alignement gagnant,
     *         ou une liste vide s'il n'y a pas de victoire
     */
    public List<Position> verifierVictoire(char symbole) {
        List<Position> alignement = new ArrayList<>();

        // Vérifier les lignes
        for (int i = 0; i < taille; i++) {
            if (alignementGagnant(grille[i][0], grille[i][1], grille[i][2], symbole, alignement, i, 0, 0, 1)) {
                return alignement;
            }
        }

        // Vérifier les colonnes
        for (int j = 0; j < taille; j++) {
            if (alignementGagnant(grille[0][j], grille[1][j], grille[2][j], symbole, alignement, 0, j, 1, 0)) {
                return alignement;
            }
        }

        // Vérifier la diagonale principale (haut-gauche vers bas-droite)
        if (alignementGagnant(grille[0][0], grille[1][1], grille[2][2], symbole, alignement, 0, 0, 1, 1)) {
            return alignement;
        }

        // Vérifier la diagonale secondaire (haut-droite vers bas-gauche)
        if (alignementGagnant(grille[0][2], grille[1][1], grille[2][0], symbole, alignement, 0, 2, 1, -1)) {
            return alignement;
        }

        return alignement;
    }

    /**
     * Vérifie si trois symboles forment un alignement gagnant.
     * Ajoute les positions à la liste alignement si c'est une victoire.
     *
     * @param a Le premier symbole
     * @param b Le deuxième symbole
     * @param c Le troisième symbole
     * @param symbole Le symbole à vérifier
     * @param alignement Liste pour stocker les positions de l'alignement
     * @param ligneDeb Ligne de départ
     * @param colonneDeb Colonne de départ
     * @param deltaLigne Direction verticale
     * @param deltaColonne Direction horizontale
     * @return true si les trois symboles sont identiques au symbole recherché
     */
    private boolean alignementGagnant(char a, char b, char c, char symbole,
                                      List<Position> alignement, int ligneDeb, int colonneDeb,
                                      int deltaLigne, int deltaColonne) {
        if (a == symbole && b == symbole && c == symbole) {
            alignement.clear();

            for (int i = 0; i < GAGNANT_ALIGNEMENT; i++) {
                int ligne = ligneDeb + i * deltaLigne;
                int colonne = colonneDeb + i * deltaColonne;
                int numPosition = ligne * taille + colonne + 1;
                alignement.add(new PositionTicTacToe(numPosition));
            }

            return true;
        }
        return false;
    }

    /**
     * Réinitialise le plateau à son état initial (vide).
     */
    private void reinitialiser() {
        for (int i = 0; i < taille; i++) {
            for (int j = 0; j < taille; j++) {
                grille[i][j] = ' ';
            }
        }
    }
}