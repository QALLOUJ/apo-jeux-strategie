package puissancequatre;

import moteur.Plateau;
import moteur.Position;

import java.util.ArrayList;
import java.util.List;

public class PlateauPuissanceQuatre implements Plateau {

    private static final int LIGNES = 6;
    private static final int COLONNES = 7;
    private static final int ALIGNEMENT_GAGNANT = 4;

    private final char[][] grille;

    public PlateauPuissanceQuatre() {
        grille = new char[LIGNES][COLONNES];
        reinitialiser();
    }

    // ===================== VALIDATION =====================

    @Override
    public boolean estPositionValide(Position position) {
        PositionPuissanceQuatre pos = (PositionPuissanceQuatre) position;
        int col = pos.getColonne(); // 1..7
        return col >= 1 && col <= COLONNES;
    }

    @Override
    public boolean estVide(Position position) {
        PositionPuissanceQuatre pos = (PositionPuissanceQuatre) position;
        return !estColonnePleine(pos.getColonne());
    }

    // ===================== JEU =====================

    @Override
    public void placerPion(Position position, char symbole) {
        PositionPuissanceQuatre pos = (PositionPuissanceQuatre) position;
        int col = pos.getColonne(); // 1..7

        if (estColonnePleine(col)) {
            throw new IllegalArgumentException("Colonne pleine");
        }

        int ligne = obtenirPositionSommet(col);
        grille[ligne][col - 1] = symbole;
    }

    @Override
    public boolean estPlein() {
        for (int c = 1; c <= COLONNES; c++) {
            if (!estColonnePleine(c)) return false;
        }
        return true;
    }

    @Override
    public char getCase(Position position) {
        PositionPuissanceQuatre pos = (PositionPuissanceQuatre) position;
        return grille[pos.getLigne() - 1][pos.getColonne() - 1];
    }

    // ===================== AFFICHAGE =====================

    @Override
    public String obtenirRepresentation() {
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < LIGNES; i++) {
            sb.append("| ");
            for (int j = 0; j < COLONNES; j++) {
                sb.append(grille[i][j] == ' ' ? ". " : grille[i][j] + " ");
            }
            sb.append("|\n");
        }
        sb.append("| 1 2 3 4 5 6 7 |");
        return sb.toString();
    }

    @Override
    public String obtenirRepresentationApercu(Position position, char symbole) {
        PositionPuissanceQuatre pos = (PositionPuissanceQuatre) position;
        int col = pos.getColonne();
        int ligne = obtenirPositionSommet(col);

        if (ligne == -1) {
            return "Colonne pleine !\n" + obtenirRepresentation();
        }

        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < LIGNES; i++) {
            sb.append("| ");
            for (int j = 0; j < COLONNES; j++) {
                if (i == ligne && j == col - 1) {
                    sb.append(">").append(symbole).append("< ");
                } else {
                    sb.append(grille[i][j] == ' ' ? ". " : grille[i][j] + " ");
                }
            }
            sb.append("|\n");
        }
        sb.append("| 1 2 3 4 5 6 7 |");
        return sb.toString();
    }

    @Override
    public String obtenirRepresentationGagnante(List<Position> positionsGagnantes) {
        boolean[][] gagnant = new boolean[LIGNES][COLONNES];

        for (Position p : positionsGagnantes) {
            PositionPuissanceQuatre pos = (PositionPuissanceQuatre) p;
            gagnant[pos.getLigne() - 1][pos.getColonne() - 1] = true;
        }

        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < LIGNES; i++) {
            sb.append("| ");
            for (int j = 0; j < COLONNES; j++) {
                char c = grille[i][j];
                if (gagnant[i][j]) {
                    sb.append("(").append(c).append(") ");
                } else {
                    sb.append(c == ' ' ? ". " : c + " ");
                }
            }
            sb.append("|\n");
        }
        sb.append("| 1 2 3 4 5 6 7 |");
        return sb.toString();
    }

    // ===================== LOGIQUE =====================

    public boolean estColonnePleine(int col) {
        return grille[0][col - 1] != ' ';
    }

    public int obtenirPositionSommet(int col) {
        for (int i = LIGNES - 1; i >= 0; i--) {
            if (grille[i][col - 1] == ' ') return i;
        }
        return -1;
    }

    public List<Position> verifierVictoire(char symbole) {
        List<Position> gagnantes = new ArrayList<>();

        int[][] directions = {
                {0, 1}, {1, 0}, {1, 1}, {-1, 1}
        };

        for (int i = 0; i < LIGNES; i++) {
            for (int j = 0; j < COLONNES; j++) {
                if (grille[i][j] != symbole) continue;

                for (int[] d : directions) {
                    List<Position> temp = new ArrayList<>();
                    for (int k = 0; k < ALIGNEMENT_GAGNANT; k++) {
                        int ni = i + k * d[0];
                        int nj = j + k * d[1];

                        if (ni < 0 || ni >= LIGNES || nj < 0 || nj >= COLONNES)
                            break;

                        if (grille[ni][nj] != symbole)
                            break;

                        temp.add(new PositionPuissanceQuatre(ni + 1, nj + 1));
                    }
                    if (temp.size() == ALIGNEMENT_GAGNANT)
                        gagnantes.addAll(temp);
                }
            }
        }
        return gagnantes;
    }

    private void reinitialiser() {
        for (int i = 0; i < LIGNES; i++)
            for (int j = 0; j < COLONNES; j++)
                grille[i][j] = ' ';
    }

    // ================== MÉTHODES POUR L’IA ==================

    public char[][] getGrille() {
        return grille;
    }

    public int getColonnes() {
        return COLONNES;
    }

    public int getLignes() {
        return LIGNES;
    }
}