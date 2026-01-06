package puissancequatre;

import moteur.Plateau;
import moteur.Position;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class PlateauPuissanceQuatre implements Plateau, Serializable {
    private static final long serialVersionUID = 1L;

    private static final int LIGNES = 6;
    private static final int COLONNES = 7;
    private static final int ALIGNEMENT_GAGNANT = 4;

    private final char[][] grille;
    //Constructeur - Initialise la grille vide.
    public PlateauPuissanceQuatre() {
        grille = new char[LIGNES][COLONNES];
        reinitialiser();
    }

    // ===================== VALIDATION =====================
    //Vérifie si une colonne est valide (entre 1 et 7)
    @Override
    public boolean estPositionValide(Position position) {
        PositionPuissanceQuatre pos = (PositionPuissanceQuatre) position;
        int col = pos.getColonne(); // 1..7
        return col >= 1 && col <= COLONNES;
    }
    //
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
    //Vérifie si toutes les colonnes sont pleines
    @Override
    public boolean estPlein() {
        for (int c = 1; c <= COLONNES; c++) {
            if (!estColonnePleine(c)) return false;
        }
        return true;
    }

    // ===================== AFFICHAGE =====================
    //Retourne la représentation actuelle du plateau
    @Override
    public String obtenirRepresentation() {
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < LIGNES; i++) {
            sb.append("| ");
            for (int j = 0; j < COLONNES; j++) {
                char c = grille[i][j];
                sb.append(String.format("%-2s", (c == ' ' ? "." : String.valueOf(c)))).append(" ");
            }
            sb.append("|\n");
        }

        sb.append("| ");
        for (int i = 1; i <= COLONNES; i++)
            sb.append(i).append("  ");
        sb.append("|");

        return sb.toString();
    }

    //Aperçu avant placement
    @Override
    public String obtenirRepresentationApercu(Position position, char symbole) {

        PositionPuissanceQuatre pos = (PositionPuissanceQuatre) position;
        int col = pos.getColonne();
        int ligne = obtenirPositionSommet(col);

        if (ligne == -1)
            return "Colonne pleine !\n" + obtenirRepresentation();

        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < LIGNES; i++) {
            sb.append("|");
            for (int j = 0; j < COLONNES; j++) {

                if (i == ligne && j == col - 1)
                    sb.append(">").append(symbole).append("< ");
                else {
                    char c = grille[i][j];
                    if (c == ' ')
                        sb.append(" .  ");
                    else
                        sb.append(" ").append(c).append("  ");
                }
            }
            sb.append("|\n");
        }

        sb.append("|");
        for (int c = 1; c <= COLONNES; c++) {
            sb.append(" ").append(c).append("  ");
        }
        sb.append("|");

        return sb.toString();
    }


    //Affichage avec positions gagnantes
    @Override
    public String obtenirRepresentationGagnante(List<Position> positionsGagnantes) {
        boolean[][] estGagnant = new boolean[LIGNES][COLONNES];

        // Marquer toutes les positions gagnantes
        for (Position pos : positionsGagnantes) {
            if (pos instanceof PositionPuissanceQuatre) {
                PositionPuissanceQuatre p = (PositionPuissanceQuatre) pos;
                int ligne = p.getLigne() - 1;
                int colonne = p.getColonne() - 1;
                estGagnant[ligne][colonne] = true;
            }
        }

        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < LIGNES; i++) {
            sb.append("| ");
            for (int j = 0; j < COLONNES; j++) {
                char c = grille[i][j];
                String caseStr;

                if (estGagnant[i][j]) {
                    caseStr = "(" + c + ") ";   // gagnant
                } else if (c == ' ') {
                    caseStr = " .  ";           // vide, centré
                } else {
                    caseStr = " " + c + "  ";   // normal, centré
                }

                sb.append(caseStr);
            }
            sb.append("|\n");
        }
        sb.append("| ");
        for (int j = 1; j <= COLONNES; j++) {
            sb.append(" " + j + "  ");
        }
        sb.append("|");

        return sb.toString();
    }




    // ===================== LOGIQUE =====================
    // Vérifie si une colonne est pleine
    public boolean estColonnePleine(int col) {
        return grille[0][col - 1] != ' ';
    }
    //Trouve la ligne disponible dans une colonne
    public int obtenirPositionSommet(int col) {
        for (int i = LIGNES - 1; i >= 0; i--) {
            if (grille[i][col - 1] == ' ') return i;
        }
        return -1;
    }
    // Detecte Victoire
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
    //Nombre de colonnes
    public int getColonnes() {
        return COLONNES;
    }
    //
    //public int getLignes() {
        //return LIGNES;

}