package tictactoe;

import moteur.Plateau;
import moteur.Position;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.HashSet;


public class PlateauTicTacToe implements Plateau, Serializable {
    private static final long serialVersionUID = 1L;

    private static final int TAILLE = 3;
    private static final int GAGNANT_ALIGNEMENT = 3;

    private final char[][] grille;

    public PlateauTicTacToe() {
        grille = new char[TAILLE][TAILLE];
        reinitialiser();
    }

    @Override
    public boolean estPositionValide(Position position) {
        PositionTicTacToe pos = (PositionTicTacToe) position;
        int p = pos.getNumPosition();
        return p >= 1 && p <= 9;
    }

    @Override
    public boolean estVide(Position position) {
        if(!estPositionValide(position)) return false;

        PositionTicTacToe pos = (PositionTicTacToe) position;
        int p = pos.getNumPosition();
        int ligne = (p - 1) / TAILLE;
        int colonne = (p - 1) % TAILLE;

        return grille[ligne][colonne] == ' ';
    }

    @Override
    public void placerPion(Position position, char symboleJoueur) {
        if (!estVide(position))
            throw new IllegalArgumentException("Case non valide");

        PositionTicTacToe pos = (PositionTicTacToe) position;
        int p = pos.getNumPosition();

        int ligne = (p - 1) / TAILLE;
        int colonne = (p - 1) % TAILLE;

        grille[ligne][colonne] = symboleJoueur;
    }

    @Override
    public boolean estPlein() {
        for (char[] row : grille)
            for (char c : row)
                if (c == ' ') return false;
        return true;
    }

    @Override
    public char getCase(Position position) {
        if (!estPositionValide(position))
            throw new IllegalArgumentException("Position invalide");

        PositionTicTacToe pos = (PositionTicTacToe) position;
        int p = pos.getNumPosition();
        int ligne = (p - 1) / TAILLE;
        int colonne = (p - 1) % TAILLE;

        return grille[ligne][colonne];
    }

    @Override

    public String obtenirRepresentation() {
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < TAILLE; i++) {
            sb.append("| ");
            for (int j = 0; j < TAILLE; j++) {
                char c = grille[i][j];

                if (c == ' ' || c == '\0') {
                    int numCase = i * TAILLE + j + 1;
                    sb.append(numCase);
                } else {
                    sb.append(c);
                }

                sb.append(" ");
            }
            sb.append("|\n");
        }

        return sb.toString();
    }

    @Override
    public String obtenirRepresentationApercu(Position position, char symbole) {
        PositionTicTacToe pos = (PositionTicTacToe) position;
        int numPos = pos.getNumPosition();

        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < TAILLE; i++) {
            sb.append("| ");
            for (int j = 0; j < TAILLE; j++) {
                int numCase = i * TAILLE + j + 1;
                char c = grille[i][j];

                if (numCase == numPos) {
                    sb.append(">").append(symbole).append("<");
                } else if (c == ' ' || c == '\0') {
                    sb.append(" " + numCase + " ");
                } else {
                    sb.append(" " + c + " ");
                }

                sb.append(" ");
            }
            sb.append("|\n");
        }

        return sb.toString();
    }

    @Override
    public String obtenirRepresentationGagnante(List<Position> positionsGagnantes) {
        // Convertir les positions gagnantes en indices
        boolean[][] estGagnant = new boolean[TAILLE][TAILLE];
        for (Position pos : positionsGagnantes) {
            PositionTicTacToe posTTT = (PositionTicTacToe) pos;
            int num = posTTT.getNumPosition();
            int ligne = (num - 1) / TAILLE;
            int colonne = (num - 1) % TAILLE;
            estGagnant[ligne][colonne] = true;
        }

        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < TAILLE; i++) {
            sb.append("| ");
            for (int j = 0; j < TAILLE; j++) {
                char c = grille[i][j];
                String caseStr;

                if (estGagnant[i][j]) {
                    // Case gagnante : 3 caractères
                    caseStr = "(" + c + ")";
                } else if (c == ' ') {
                    // Case vide : 3 caractères centrées
                    caseStr = " . ";
                } else {
                    // Case normale : 3 caractères centrées
                    caseStr = " " + c + " ";
                }

                sb.append(caseStr);
            }
            sb.append(" |\n");
        }

        return sb.toString();
    }


    private void reinitialiser() {
        for (int i = 0; i < TAILLE; i++)
            for (int j = 0; j < TAILLE; j++)
                grille[i][j] = ' ';
    }
    /**
     * Vérifie s'il y a une victoire pour un symbole donné
     * Retourne la liste des positions formant l'alignement gagnant.
     *
     * @param symbole Le symbole à vérifier ('X' ou 'O')
     * @return Une liste contenant les positions de l'alignement gagnant,
     *         ou une liste vide s'il n'y a pas de victoire
     */
    public List<Position> verifierVictoire(char symbole) {
        // Utiliser un Set pour éviter les doublons si un pion fait partie de plusieurs alignements
        Set<Position> positionsGagnantes = new HashSet<>();

        // Vérifier toutes les lignes
        for (int i = 0; i < TAILLE; i++) {
            alignementGagnant(grille[i][0], grille[i][1], grille[i][2], symbole, positionsGagnantes, i, 0, 0, 1);
        }

        // Vérifier toutes les colonnes
        for (int j = 0; j < TAILLE; j++) {
            alignementGagnant(grille[0][j], grille[1][j], grille[2][j], symbole, positionsGagnantes, 0, j, 1, 0);
        }

        // Vérifier la diagonale principale
        alignementGagnant(grille[0][0], grille[1][1], grille[2][2], symbole, positionsGagnantes, 0, 0, 1, 1);

        // Vérifier la diagonale secondaire
        alignementGagnant(grille[0][2], grille[1][1], grille[2][0], symbole, positionsGagnantes, 0, 2, 1, -1);

        // Retourner toutes les positions gagnantes détectées
        return new ArrayList<>(positionsGagnantes);
    }

    /**
     * Ajoute au Set les positions d'un alignement gagnant s'il existe
     *
     * @param c1, c2, c3 : les cases à vérifier
     * @param symbole : symbole du joueur ('X' ou 'O')
     * @param positionsGagnantes : Set pour stocker toutes les positions gagnantes
     * @param startLigne, startColonne : position de départ
     * @param deltaLigne, deltaColonne : direction (ligne et colonne) pour parcourir l'alignement
     */
    private void alignementGagnant(char c1, char c2, char c3, char symbole,
                                   Set<Position> positionsGagnantes,
                                   int startLigne, int startColonne,
                                   int deltaLigne, int deltaColonne) {
        if (c1 == symbole && c2 == symbole && c3 == symbole) {
            for (int k = 0; k < 3; k++) {
                int ligne = startLigne + k * deltaLigne;
                int colonne = startColonne + k * deltaColonne;
                positionsGagnantes.add(new PositionTicTacToe(ligne * TAILLE + colonne + 1));
            }
        }
    }

    /**
     * Méthode privée pour vérifier un alignement
     */
    private boolean alignementGagnant(char a, char b, char c, char symbole,
                                      List<Position> alignement, int ligneDeb, int colonneDeb,
                                      int deltaLigne, int deltaColonne) {
        if (a == symbole && b == symbole && c == symbole) {
            alignement.clear();

            for (int i = 0; i < GAGNANT_ALIGNEMENT; i++) {
                int ligne = ligneDeb + i * deltaLigne;
                int colonne = colonneDeb + i * deltaColonne;
                int numPosition = ligne * TAILLE + colonne + 1;
                alignement.add(new PositionTicTacToe(numPosition));
            }

            return true;
        }
        return false;
    }
    // 1. Pour l'affichage dans AffichageTerminal
    public char[][] getGrille() {
        return grille;
    }

    // 2. Pour l'affichage dans AffichageTerminal
    public int getTaille() {
        return TAILLE;
    }

    // 3. Pour la confirmation de placement dans MoteurDeJeu
    public String obtenirApercu(Position position, char symbole) {
        if (!estPositionValide(position)) {
            return "Position invalide !\n" + obtenirRepresentation();
        }

        PositionTicTacToe pos = (PositionTicTacToe) position;
        int p = pos.getNumPosition();
        int ligne = (p - 1) / TAILLE;
        int colonne = (p - 1) % TAILLE;

        // Vérifier si la case est vide
        if (grille[ligne][colonne] != ' ') {
            return "Case déjà occupée !\n" + obtenirRepresentation();
        }

        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < TAILLE; i++) {
            sb.append("| ");
            for (int j = 0; j < TAILLE; j++) {
                if (i == ligne && j == colonne) {
                    sb.append(">").append(symbole).append("<");
                } else {
                    char c = grille[i][j];
                    sb.append(c == ' ' ? (i * TAILLE + j + 1) : c).append(" ");
                }
            }
            sb.append("|\n");
        }

        return sb.toString();
    }
}
