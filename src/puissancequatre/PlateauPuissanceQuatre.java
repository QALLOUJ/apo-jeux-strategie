package puissancequatre;

import moteur.Plateau;
import moteur.Position;
import java.util.ArrayList;
import java.util.List;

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
        int colonne = pos.getColonne();
        return colonne >= 1 && colonne <= COLONNES;
    }

    @Override
    public boolean estVide(Position position) {
        if (!estPositionValide(position)) return false;
        PositionPuissanceQuatre pos = (PositionPuissanceQuatre) position;
        return !estColonnePleine(pos.getColonne());
    }

    @Override
    public void placerPion(Position position, char symboleJoueur) {
        if (!estVide(position))
            throw new IllegalArgumentException("Colonne invalide ou pleine");

        PositionPuissanceQuatre pos = (PositionPuissanceQuatre) position;
        int colonne = pos.getColonne();

        int ligne = obtenirPositionSommet(colonne);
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
        int colonne = pos.getColonne() - 1;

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

        sb.append("  1 2 3 4 5 6 7 ");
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
}
