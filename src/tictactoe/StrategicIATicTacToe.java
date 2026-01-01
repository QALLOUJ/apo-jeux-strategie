package tictactoe;

import moteur.*;

import java.io.Serializable;

public class StrategicIATicTacToe extends StrategicIA implements Serializable {

    @Override
    public String choisirAction(Plateau plateau, Joueur ia) {

        PlateauTicTacToe p = (PlateauTicTacToe) plateau;

        // ⚠️ COPIE de la grille (important)
        char[][] grille = copierGrille(p.getGrille());

        int meilleurScore = Integer.MIN_VALUE;
        int meilleurCoup = -1;

        for (int i = 0; i < 9; i++) {
            int l = i / 3;
            int c = i % 3;

            if (grille[l][c] == ' ') {
                grille[l][c] = ia.getSymbole();
                int score = minimax(grille, false, ia.getSymbole());
                grille[l][c] = ' ';

                if (score > meilleurScore) {
                    meilleurScore = score;
                    meilleurCoup = i + 1; // 1..9
                }
            }
        }
        return String.valueOf(meilleurCoup);
    }

    // ================= MINIMAX =================

    private int minimax(char[][] grille, boolean isMax, char iaSymbole) {
        char humain = (iaSymbole == 'X') ? 'O' : 'X';

        if (gagne(grille, iaSymbole)) return 10;
        if (gagne(grille, humain)) return -10;
        if (plein(grille)) return 0;

        int best = isMax ? Integer.MIN_VALUE : Integer.MAX_VALUE;

        for (int i = 0; i < 9; i++) {
            int l = i / 3;
            int c = i % 3;

            if (grille[l][c] == ' ') {
                grille[l][c] = isMax ? iaSymbole : humain;
                int score = minimax(grille, !isMax, iaSymbole);
                grille[l][c] = ' ';

                best = isMax ? Math.max(best, score) : Math.min(best, score);
            }
        }
        return best;
    }

    // ================= OUTILS =================

    private boolean plein(char[][] g) {
        for (char[] r : g)
            for (char c : r)
                if (c == ' ') return false;
        return true;
    }

    private boolean gagne(char[][] g, char s) {
        for (int i = 0; i < 3; i++) {
            if (g[i][0] == s && g[i][1] == s && g[i][2] == s) return true;
            if (g[0][i] == s && g[1][i] == s && g[2][i] == s) return true;
        }
        return (g[0][0] == s && g[1][1] == s && g[2][2] == s)
            || (g[0][2] == s && g[1][1] == s && g[2][0] == s);
    }

    private char[][] copierGrille(char[][] g) {
        char[][] copie = new char[3][3];
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++)
                copie[i][j] = g[i][j];
        return copie;
    }
}
