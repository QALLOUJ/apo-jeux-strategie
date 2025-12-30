package puissancequatre;

import moteur.Plateau;
import moteur.Position;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class PlateauPuissanceQuatre implements Plateau {

    private static final int LIGNES = 6;
    private static final int COLONNES = 7;
    private static final int GAGNANT_ALIGNEMENT = 4;

    private final char[][] grille;

    public PlateauPuissanceQuatre() {
        grille = new char[LIGNES][COLONNES];
        reinitialiser();
    }

    @Override
    public boolean estPositionValide(Position position) {
        PositionPuissanceQuatre pos = (PositionPuissanceQuatre) position;
        int colonne = pos.getColonneIndex();
        return colonne >= 1 && colonne <= COLONNES;
    }

    @Override
    public boolean estVide(Position position) {
        if (!estPositionValide(position)) return false;
        PositionPuissanceQuatre pos = (PositionPuissanceQuatre) position;
        return !estColonnePleine(pos.getColonneIndex());
    }

    @Override
    public void placerPion(Position position, char symboleJoueur) {
        PositionPuissanceQuatre pos = (PositionPuissanceQuatre) position;
        int colonne = pos.getColonneIndex(); // 1-based

        // 1️⃣ Vérifier que la colonne n'est pas pleine
        if (estColonnePleine(colonne)) {
            throw new IllegalArgumentException("Colonne pleine");
        }

        // 2️⃣ Trouver la première ligne vide (gravité)
        int ligne = obtenirPositionSommet(colonne);

        // 3️⃣ Placer le pion
        grille[ligne][colonne - 1] = symboleJoueur;
    }



    @Override
    public boolean estPlein() {
        for (int c = 1; c <= COLONNES; c++)
            if (!estColonnePleine(c)) return false;
        return true;
    }

    @Override
    public char getCase(Position position) {
        if (!estPositionValide(position))
            throw new IllegalArgumentException("Position invalide");

        PositionPuissanceQuatre pos = (PositionPuissanceQuatre) position;
        int colonne = pos.getColonneIndex() - 1;

        for (int i = 0; i < LIGNES; i++)
            if (grille[i][colonne] != ' ')
                return grille[i][colonne];

        return ' ';
    }

    @Override
    public String obtenirRepresentation() {
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < LIGNES; i++) {
            sb.append("| ");
            for (int j = 0; j < COLONNES; j++) {
                sb.append(grille[i][j] == ' ' ? "." : grille[i][j]).append(" ");
            }
            sb.append("|\n");
        }

        sb.append("| 1 2 3 4 5 6 7 |");
        return sb.toString();
    }

    @Override
    public String obtenirRepresentationApercu(Position position, char symbole) {
        PositionPuissanceQuatre pos = (PositionPuissanceQuatre) position;
        int colonne = pos.getColonneIndex();
        int ligneVide = obtenirPositionSommet(colonne);

        if (ligneVide == -1) return "Colonne pleine !\n" + obtenirRepresentation();

        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < LIGNES; i++) {
            sb.append("| ");
            for (int j = 0; j < COLONNES; j++) {
                if (i == ligneVide && j == colonne - 1) {
                    sb.append(">").append(symbole).append("< ");
                } else {
                    char c = grille[i][j];
                    sb.append(c == ' ' ? " . " : " " + c + " ").append(" ");
                }
            }
            sb.append("|\n");
        }
        sb.append("|  1   2   3   4   5   6   7  |");
        return sb.toString();
    }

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

        // Numérotation des colonnes
        sb.append("| ");
        for (int j = 1; j <= COLONNES; j++) {
            sb.append(" " + j + "  ");
        }
        sb.append("|");

        return sb.toString();
    }


    public boolean estColonnePleine(int colonne) {
        return grille[0][colonne - 1] != ' ';
    }

    public int obtenirPositionSommet(int colonne) {
        for (int i = LIGNES - 1; i >= 0; i--)
            if (grille[i][colonne - 1] == ' ')
                return i;
        return -1;
    }

    private void reinitialiser() {
        for (int i = 0; i < LIGNES; i++)
            for (int j = 0; j < COLONNES; j++)
                grille[i][j] = ' ';
    }
    public List<Position> verifierVictoire(char symbole) {
        List<Position> alignements = new ArrayList<>();

        // Vérifier lignes
        for (int i = 0; i < LIGNES; i++) {
            for (int j = 0; j <= COLONNES - GAGNANT_ALIGNEMENT; j++) {
                boolean gagne = true;
                for (int k = 0; k < GAGNANT_ALIGNEMENT; k++) {
                    if (grille[i][j + k] != symbole) {
                        gagne = false;
                        break;
                    }
                }
                if (gagne) {
                    for (int k = 0; k < GAGNANT_ALIGNEMENT; k++) {
                        PositionPuissanceQuatre pos = new PositionPuissanceQuatre(i + 1, j + k + 1);
                        if (!alignements.contains(pos)) alignements.add(pos);
                    }
                }
            }
        }

        // Vérifier colonnes
        for (int j = 0; j < COLONNES; j++) {
            for (int i = 0; i <= LIGNES - GAGNANT_ALIGNEMENT; i++) {
                boolean gagne = true;
                for (int k = 0; k < GAGNANT_ALIGNEMENT; k++) {
                    if (grille[i + k][j] != symbole) {
                        gagne = false;
                        break;
                    }
                }
                if (gagne) {
                    for (int k = 0; k < GAGNANT_ALIGNEMENT; k++) {
                        PositionPuissanceQuatre pos = new PositionPuissanceQuatre(i + k + 1, j + 1);
                        if (!alignements.contains(pos)) alignements.add(pos);
                    }
                }
            }
        }

        // Vérifier diagonales descendantes (\)
        for (int i = 0; i <= LIGNES - GAGNANT_ALIGNEMENT; i++) {
            for (int j = 0; j <= COLONNES - GAGNANT_ALIGNEMENT; j++) {
                boolean gagne = true;
                for (int k = 0; k < GAGNANT_ALIGNEMENT; k++) {
                    if (grille[i + k][j + k] != symbole) {
                        gagne = false;
                        break;
                    }
                }
                if (gagne) {
                    for (int k = 0; k < GAGNANT_ALIGNEMENT; k++) {
                        PositionPuissanceQuatre pos = new PositionPuissanceQuatre(i + k + 1, j + k + 1);
                        if (!alignements.contains(pos)) alignements.add(pos);
                    }
                }
            }
        }

        // Vérifier diagonales montantes (/)
        for (int i = GAGNANT_ALIGNEMENT - 1; i < LIGNES; i++) {
            for (int j = 0; j <= COLONNES - GAGNANT_ALIGNEMENT; j++) {
                boolean gagne = true;
                for (int k = 0; k < GAGNANT_ALIGNEMENT; k++) {
                    if (grille[i - k][j + k] != symbole) {
                        gagne = false;
                        break;
                    }
                }
                if (gagne) {
                    for (int k = 0; k < GAGNANT_ALIGNEMENT; k++) {
                        PositionPuissanceQuatre pos = new PositionPuissanceQuatre(i - k + 1, j + k + 1);
                        if (!alignements.contains(pos)) alignements.add(pos);
                    }
                }
            }
        }

        return alignements;
    }


    public char[][] getGrille() {
        return grille;
    }

    /**
     * Retourne le nombre de lignes
     */
    public int getLignes() {
        return LIGNES;
    }

    /**
     * Retourne le nombre de colonnes
     */
    public int getColonnes() {
        return COLONNES;
    }
    public String obtenirApercu(Position position, char symbole) {
        PositionPuissanceQuatre pos = (PositionPuissanceQuatre) position;
        int colonne = pos.getColonneIndex();
        int ligneVide = obtenirPositionSommet(colonne);

        if (ligneVide == -1) {
            return "Colonne pleine !\n" + obtenirRepresentation();
        }

        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < LIGNES; i++) {
            sb.append("| ");
            for (int j = 0; j < COLONNES; j++) {
                if (i == ligneVide && j == colonne - 1) {
                    sb.append(">").append(symbole).append("<");
                } else {
                    char c = grille[i][j];
                    sb.append(c == ' ' ? "." : c).append(" ");
                }
            }
            sb.append("|\n");
        }

        sb.append("  1 2 3 4 5 6 7");
        return sb.toString();
    }


}



