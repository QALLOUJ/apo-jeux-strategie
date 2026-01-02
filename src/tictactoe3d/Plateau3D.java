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
    private char[][][] grille;

    public Plateau3D() {
        grille = new char[3][3][3];
        initialiser();
    }


    public void initialiser() {
        for (int n = 0; n < 3; n++) {
            for (int l = 0; l < 3; l++) {
                for (int c = 0; c < 3; c++) {
                    grille[n][l][c] = ' ';
                }
            }
        }
    }

    public char obtenirValeur(Position3D pos) {
        return grille[pos.getNiveauIndex()][pos.getLigne()][pos.getColonne()];
    }

    public void placerSymbole(Position3D pos, char symbole) {
        grille[pos.getNiveauIndex()][pos.getLigne()][pos.getColonne()] = symbole;
    }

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



    @Override
    public String obtenirRepresentation() {
        return obtenirRepresentationAvecPositions(null);
    }

    /**
     * Représentation avec positions gagnantes entre parenthèses
     * Format fixe : 5 caractères par case
     */
    private String obtenirRepresentationAvecPositions(List<Position> positionsGagnantes) {

        Set<String> posGagnantesSet = new HashSet<>();
        if (positionsGagnantes != null) {
            for (Position p : positionsGagnantes) {
                Position3D p3d = (Position3D) p;
                posGagnantesSet.add(p3d.getNiveauIndex() + "-" + p3d.getLigne() + "-" + p3d.getColonne());
            }
        }

        StringBuilder sb = new StringBuilder();
        char[] niveaux = {'a', 'b', 'c'};

        for (int ligne = 0; ligne < 3; ligne++) {
            for (char n : niveaux) {
                sb.append("| ");

                char[][] niv = grille[n - 'a'];

                for (int col = 0; col < 3; col++) {
                    char val = niv[ligne][col];
                    String posKey = (n - 'a') + "-" + ligne + "-" + col;
                    boolean isWinning = posGagnantesSet.contains(posKey);

                    String caseStr;

                    if (val == ' ') {
                        int num = ligne * 3 + (col + 1);
                        caseStr = n + "" + num;
                    } else if (isWinning) {
                        caseStr = "(" + val + ")";
                    } else {
                        caseStr = "" + val;
                    }

                    // Formater sur 5 caractères
                    while (caseStr.length() < 6) {
                        caseStr = " " + caseStr;
                    }

                    sb.append(caseStr);
                }

                sb.append(" | ");
            }
            sb.append("\n");
        }

        return sb.toString();
    }

    @Override
    public String obtenirRepresentationApercu(Position pos, char symbole) {
        Position3D p = (Position3D) pos;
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
                        caseStr = ">" + symbole + "<";
                    } else {
                        char val = grille[niv - 'a'][ligne][col];

                        if (val == ' ') {
                            int num = ligne * 3 + (col + 1);
                            caseStr = niv + "" + num;
                        } else {
                            caseStr = "" + val;
                        }
                    }

                    // Formater sur 5 caractères
                    while (caseStr.length() < 6) {
                        caseStr = " " + caseStr;
                    }

                    sb.append(caseStr);
                }

                sb.append(" | ");
            }
            sb.append("\n");
        }

        return sb.toString();
    }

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

    public List<Position> verifierVictoire(char symbole) {
        Set<Position> positionsGagnantes = new HashSet<>();

        // Vérifier toutes les lignes
        for (int n = 0; n < 3; n++) {
            for (int l = 0; l < 3; l++) {
                alignementGagnant3D(grille[n][l][0], grille[n][l][1], grille[n][l][2], symbole,
                        positionsGagnantes, n, l, 0, 0, 0, 1);
            }
        }

        // Vérifier toutes les colonnes
        for (int n = 0; n < 3; n++) {
            for (int c = 0; c < 3; c++) {
                alignementGagnant3D(grille[n][0][c], grille[n][1][c], grille[n][2][c], symbole,
                        positionsGagnantes, n, 0, c, 0, 1, 0);
            }
        }

        // Vérifier toutes les profondeurs
        for (int l = 0; l < 3; l++) {
            for (int c = 0; c < 3; c++) {
                alignementGagnant3D(grille[0][l][c], grille[1][l][c], grille[2][l][c], symbole,
                        positionsGagnantes, 0, l, c, 1, 0, 0);
            }
        }

        // Diagonales dans les plans XY
        for (int n = 0; n < 3; n++) {
            alignementGagnant3D(grille[n][0][0], grille[n][1][1], grille[n][2][2], symbole,
                    positionsGagnantes, n, 0, 0, 0, 1, 1);
            alignementGagnant3D(grille[n][0][2], grille[n][1][1], grille[n][2][0], symbole,
                    positionsGagnantes, n, 0, 2, 0, 1, -1);
        }

        // Diagonales dans les plans YZ
        for (int l = 0; l < 3; l++) {
            alignementGagnant3D(grille[0][l][0], grille[1][l][1], grille[2][l][2], symbole,
                    positionsGagnantes, 0, l, 0, 1, 0, 1);
            alignementGagnant3D(grille[0][l][2], grille[1][l][1], grille[2][l][0], symbole,
                    positionsGagnantes, 0, l, 2, 1, 0, -1);
        }

        // Diagonales dans les plans XZ
        for (int c = 0; c < 3; c++) {
            alignementGagnant3D(grille[0][0][c], grille[1][1][c], grille[2][2][c], symbole,
                    positionsGagnantes, 0, 0, c, 1, 1, 0);
            alignementGagnant3D(grille[0][2][c], grille[1][1][c], grille[2][0][c], symbole,
                    positionsGagnantes, 0, 2, c, 1, -1, 0);
        }

        // Grandes diagonales 3D
        alignementGagnant3D(grille[0][0][0], grille[1][1][1], grille[2][2][2], symbole,
                positionsGagnantes, 0, 0, 0, 1, 1, 1);
        alignementGagnant3D(grille[0][0][2], grille[1][1][1], grille[2][2][0], symbole,
                positionsGagnantes, 0, 0, 2, 1, 1, -1);
        alignementGagnant3D(grille[0][2][0], grille[1][1][1], grille[2][0][2], symbole,
                positionsGagnantes, 0, 2, 0, 1, -1, 1);
        alignementGagnant3D(grille[0][2][2], grille[1][1][1], grille[2][0][0], symbole,
                positionsGagnantes, 0, 2, 2, 1, -1, -1);

        return new ArrayList<>(positionsGagnantes);
    }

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

    public char[][][] getGrille() {
        return grille;
    }

    @Override
    public String toString() {
        return obtenirRepresentation();
    }
}