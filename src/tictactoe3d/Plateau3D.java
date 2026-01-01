package tictactoe3d;

import moteur.Plateau;
import moteur.Position;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.HashSet;
import java.util.Set;

/**
 * Plateau 3D pour TicTacToe (3x3x3)
 */
public class Plateau3D implements Plateau, Serializable {

    private static final long serialVersionUID = 1L;
    private char[][][] grille;   // grille[niveau][ligne][colonne]

    public Plateau3D() {
        grille = new char[3][3][3];
        initialiser();
    }

    /** Initialise le plateau */
    public void initialiser() {
        for (int n = 0; n < 3; n++) {
            for (int l = 0; l < 3; l++) {
                for (int c = 0; c < 3; c++) {
                    grille[n][l][c] = ' ';
                }
            }
        }
    }

    /** Récupérer une valeur */
    public char obtenirValeur(Position3D pos) {
        return grille[pos.getNiveauIndex()][pos.getLigne()][pos.getColonne()];
    }

    /** Placer symbole */
    public void placerSymbole(Position3D pos, char symbole) {
        grille[pos.getNiveauIndex()][pos.getLigne()][pos.getColonne()] = symbole;
    }

    /** ====================== IMPLEMENTATIONS INTERFACE PLATEAU ====================== */

    @Override
    public boolean estVide(Position pos) {
        Position3D p = (Position3D) pos;
        return obtenirValeur(p) == ' ';
    }
    @Override
    public boolean estPlein() {
        for (int n = 0; n < 3; n++) {
            for (int l = 0; l < 3; l++) {
                for (int c = 0; c < 3; c++) {
                    if (grille[n][l][c] == ' ') {
                        return false;
                    }
                }
            }
        }
        return true;
    }
    @Override
    public void placerPion(Position pos, char symbole) {
        Position3D p = (Position3D) pos;
        placerSymbole(p, symbole);
    }


    @Override
    public boolean estPositionValide(Position pos) {
        if (!(pos instanceof Position3D)) return false;
        return ((Position3D) pos).estValide();
    }

    /** 🔥 demandé : getCase(Position) */
    @Override
    public char getCase(Position pos) {
        Position3D p = (Position3D) pos;
        return obtenirValeur(p);
    }


    @Override
    public String obtenirRepresentation() {
        return obtenirRepresentationAvecPositions(null);
    }

    /**
     * Représentation avec positions gagnantes en surbrillance
     * Chaque case fait exactement 3 caractères (format standard)
     */
    private String obtenirRepresentationAvecPositions(List<Position> positionsGagnantes) {

        Set<String> posGagnantesSet = new HashSet<>();

        if (positionsGagnantes != null) {
            for (Position p : positionsGagnantes) {
                Position3D p3d = (Position3D) p;

                int ligne = p3d.getLigne();
                int col = p3d.getColonne();
                int nivIndex = p3d.getNiveauIndex();

                posGagnantesSet.add(nivIndex + "-" + ligne + "-" + col);
            }
        }

        StringBuilder sb = new StringBuilder();
        char[] niveaux = {'a','b','c'};

        for (int ligne = 0; ligne < 3; ligne++) {
            for (char n : niveaux) {
                sb.append("| ");

                char[][] niv = grille[n - 'a'];

                for (int col = 0; col < 3; col++) {

                    char val = niv[ligne][col];
                    String key = (n - 'a') + "-" + ligne + "-" + col;

                    boolean isWinning = posGagnantesSet.contains(key);

                    String caseStr;

                    if (val == ' ') {
                        int num = ligne * 3 + (col + 1);
                        caseStr = n + "" + num;
                    } else if (isWinning) {
                        caseStr = "(" + val + ")";
                    } else {
                        caseStr = "" + val;
                    }

                    sb.append(caseStr).append(" ");
                }

                sb.append("| ");
            }

            sb.append("\n");
        }

        return sb.toString();
    }


    @Override
    public String obtenirRepresentationApercu(Position pos, char symbole) {
        Position3D p = (Position3D) pos;
        char ancien = grille[p.getNiveauIndex()][p.getLigne()][p.getColonne()];

        StringBuilder sb = new StringBuilder();
        char[] niveaux = {'a', 'b', 'c'};

        sb.append("\nAPERÇU DU COUP :\n");

        for (int ligne = 0; ligne < 3; ligne++) {
            for (char niv : niveaux) {
                sb.append("| ");
                for (int col = 0; col < 3; col++) {
                    boolean isTarget =
                            niv == p.getNiveau() &&
                                    ligne == p.getLigne() &&
                                    col == p.getColonne();

                    String caseStr;
                    if (isTarget) {
                        // Cas cible : >X< (3 caractères)
                        caseStr = ">" + symbole + "<";
                    } else {
                        char val = grille[niv - 'a'][ligne][col];
                        if (val == ' ') {
                            // Case vide : 2 caractères (lettre + chiffre)
                            int num = ligne * 3 + col + 1;
                            caseStr = niv + "" + num;
                        } else {
                            // Case occupée : 1 caractère
                            caseStr = "" + val;
                        }
                    }

                    sb.append(caseStr);
                    sb.append(" ");
                }
                sb.append("| ");
            }
            sb.append("\n");
        }

        grille[p.getNiveauIndex()][p.getLigne()][p.getColonne()] = ancien;
        return sb.toString();
    }

    /** 🔥 demandé : représentation gagnante - avec symboles entre parenthèses */
    @Override
    public String obtenirRepresentationGagnante(List<Position> positions) {
        StringBuilder sb = new StringBuilder();
        sb.append(obtenirRepresentationAvecPositions(positions));

        sb.append("\nPositions gagnantes : ");
        for (Position p : positions) {
            sb.append(p.toString()).append(" ");
        }

        return sb.toString();
    }

    /**
     * Vérifie s'il y a une victoire pour un symbole donné
     * Retourne la liste des positions formant l'alignement gagnant.
     * Vérifie en 3D : lignes, colonnes, profondeurs, et diagonales 3D
     *
     * @param symbole Le symbole à vérifier ('X' ou 'O')
     * @return Une liste contenant les positions de l'alignement gagnant,
     *         ou une liste vide s'il n'y a pas de victoire
     */
    public List<Position> verifierVictoire(char symbole) {
        Set<Position> positionsGagnantes = new HashSet<>();

        // Vérifier toutes les lignes (dans chaque niveau et chaque ligne)
        for (int n = 0; n < 3; n++) {
            for (int l = 0; l < 3; l++) {
                alignementGagnant3D(grille[n][l][0], grille[n][l][1], grille[n][l][2], symbole,
                        positionsGagnantes, n, l, 0, 0, 0, 1);
            }
        }

        // Vérifier toutes les colonnes (dans chaque niveau et chaque colonne)
        for (int n = 0; n < 3; n++) {
            for (int c = 0; c < 3; c++) {
                alignementGagnant3D(grille[n][0][c], grille[n][1][c], grille[n][2][c], symbole,
                        positionsGagnantes, n, 0, c, 0, 1, 0);
            }
        }

        // Vérifier toutes les profondeurs (dans chaque ligne et chaque colonne)
        for (int l = 0; l < 3; l++) {
            for (int c = 0; c < 3; c++) {
                alignementGagnant3D(grille[0][l][c], grille[1][l][c], grille[2][l][c], symbole,
                        positionsGagnantes, 0, l, c, 1, 0, 0);
            }
        }

        // Vérifier les diagonales dans les plans XY (constant Z) - mêmes niveaux
        for (int n = 0; n < 3; n++) {
            // Diagonale principale (\\)
            alignementGagnant3D(grille[n][0][0], grille[n][1][1], grille[n][2][2], symbole,
                    positionsGagnantes, n, 0, 0, 0, 1, 1);
            // Diagonale secondaire (/)
            alignementGagnant3D(grille[n][0][2], grille[n][1][1], grille[n][2][0], symbole,
                    positionsGagnantes, n, 0, 2, 0, 1, -1);
        }

        // Vérifier les diagonales dans les plans YZ (constant X)
        for (int l = 0; l < 3; l++) {
            // Diagonale principale
            alignementGagnant3D(grille[0][l][0], grille[1][l][1], grille[2][l][2], symbole,
                    positionsGagnantes, 0, l, 0, 1, 0, 1);
            // Diagonale secondaire
            alignementGagnant3D(grille[0][l][2], grille[1][l][1], grille[2][l][0], symbole,
                    positionsGagnantes, 0, l, 2, 1, 0, -1);
        }

        // Vérifier les diagonales dans les plans XZ (constant Y)
        for (int c = 0; c < 3; c++) {
            // Diagonale principale
            alignementGagnant3D(grille[0][0][c], grille[1][1][c], grille[2][2][c], symbole,
                    positionsGagnantes, 0, 0, c, 1, 1, 0);
            // Diagonale secondaire
            alignementGagnant3D(grille[0][2][c], grille[1][1][c], grille[2][0][c], symbole,
                    positionsGagnantes, 0, 2, c, 1, -1, 0);
        }

        // Vérifier les 4 grandes diagonales 3D
        // Diagonale 1: (0,0,0) -> (1,1,1) -> (2,2,2)
        alignementGagnant3D(grille[0][0][0], grille[1][1][1], grille[2][2][2], symbole,
                positionsGagnantes, 0, 0, 0, 1, 1, 1);
        // Diagonale 2: (0,0,2) -> (1,1,1) -> (2,2,0)
        alignementGagnant3D(grille[0][0][2], grille[1][1][1], grille[2][2][0], symbole,
                positionsGagnantes, 0, 0, 2, 1, 1, -1);
        // Diagonale 3: (0,2,0) -> (1,1,1) -> (2,0,2)
        alignementGagnant3D(grille[0][2][0], grille[1][1][1], grille[2][0][2], symbole,
                positionsGagnantes, 0, 2, 0, 1, -1, 1);
        // Diagonale 4: (0,2,2) -> (1,1,1) -> (2,0,0)
        alignementGagnant3D(grille[0][2][2], grille[1][1][1], grille[2][0][0], symbole,
                positionsGagnantes, 0, 2, 2, 1, -1, -1);

        return new ArrayList<>(positionsGagnantes);
    }

    /**
     * Ajoute au Set les positions d'un alignement gagnant s'il existe (3D)
     *
     * @param c1, c2, c3 : les cases à vérifier
     * @param symbole : symbole du joueur ('X' ou 'O')
     * @param positionsGagnantes : Set pour stocker toutes les positions gagnantes
     * @param startNiv, startLigne, startCol : position de départ
     * @param deltaNiv, deltaLigne, deltaCol : direction (niveaux, lignes, colonnes) pour parcourir l'alignement
     */
    private void alignementGagnant3D(char c1, char c2, char c3, char symbole,
                                     Set<Position> positionsGagnantes,
                                     int startNiv, int startLigne, int startCol,
                                     int deltaNiv, int deltaLigne, int deltaCol) {
        if (c1 == symbole && c2 == symbole && c3 == symbole) {
            for (int k = 0; k < 3; k++) {
                int niv = startNiv + k * deltaNiv;
                int ligne = startLigne + k * deltaLigne;
                int col = startCol + k * deltaCol;
                char niveau = (char) ('a' + niv);
                int position = ligne * 3 + col + 1;
                positionsGagnantes.add(new Position3D(niveau, position));
            }
        }
    }

    /** Pour Etat */
    public char[][][] getGrille() {
        return grille;
    }

    @Override
    public String toString() {
        return obtenirRepresentation();
    }
}