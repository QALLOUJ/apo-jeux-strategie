package tictactoe;

import moteur.Plateau;
import moteur.Position;
import java.util.ArrayList;
import java.util.List;

public class PlateauTicTacToe implements Plateau {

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
                sb.append(c == ' ' ? (i * TAILLE + j + 1) : c).append(" ");
            }
            sb.append("|\n");
        }

        return sb.toString();
    }

    private void reinitialiser() {
        for (int i = 0; i < TAILLE; i++)
            for (int j = 0; j < TAILLE; j++)
                grille[i][j] = ' ';
    }
}
