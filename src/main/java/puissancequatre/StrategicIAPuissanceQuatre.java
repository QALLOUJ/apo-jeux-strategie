package puissancequatre;

import moteur.*;

import java.io.Serializable;
import java.util.*;

public class StrategicIAPuissanceQuatre extends StrategicIA implements Serializable {

    private static final int PROFONDEUR = 2;
    private final Random random = new Random();

    @Override
    public String choisirAction(Plateau plateau, Joueur ia) {

        PlateauPuissanceQuatre p = (PlateauPuissanceQuatre) plateau;
        char[][] grille = p.getGrille();

        char moi = ia.getSymbole();
        char adv = (moi == 'X') ? 'O' : 'X';

        int meilleurScore = Integer.MIN_VALUE;
        List<Integer> meilleursCoups = new ArrayList<>();

        for (int col = 0; col < p.getColonnes(); col++) {
            int ligne = ligneLibre(grille, col);
            if (ligne == -1) continue;

            char[][] copie = copierGrille(grille);
            copie[ligne][col] = moi;

            int score = minimax(copie, PROFONDEUR - 1, false, moi, adv);

            if (score > meilleurScore) {
                meilleurScore = score;
                meilleursCoups.clear();
                meilleursCoups.add(col);
            } else if (score == meilleurScore) {
                meilleursCoups.add(col);
            }
        }

        int choix = meilleursCoups.get(random.nextInt(meilleursCoups.size()));
        return String.valueOf(choix + 1); // 1..7
    }

    // ================= MINIMAX =================

    private int minimax(char[][] g, int profondeur, boolean max, char moi, char adv) {

        if (victoire(g, moi)) return 100;
        if (victoire(g, adv)) return -100;
        if (profondeur == 0) return evaluation(g, moi, adv);

        int meilleur = max ? Integer.MIN_VALUE : Integer.MAX_VALUE;

        for (int col = 0; col < g[0].length; col++) {
            int ligne = ligneLibre(g, col);
            if (ligne == -1) continue;

            char[][] copie = copierGrille(g);
            copie[ligne][col] = max ? moi : adv;

            int score = minimax(copie, profondeur - 1, !max, moi, adv);

            meilleur = max ? Math.max(meilleur, score) : Math.min(meilleur, score);
        }

        return meilleur;
    }

    // ================= OUTILS =================

    private int evaluation(char[][] g, char moi, char adv) {
        int score = 0;
        score += compterAlignements(g, moi, 3) * 10;
        score += compterAlignements(g, moi, 2) * 3;
        score -= compterAlignements(g, adv, 3) * 12;
        return score;
    }

    private int compterAlignements(char[][] g, char s, int n) {
        int count = 0;
        for (int i = 0; i < g.length; i++)
            for (int j = 0; j < g[0].length; j++)
                if (check(g, i, j, 1, 0, s, n) ||
                    check(g, i, j, 0, 1, s, n) ||
                    check(g, i, j, 1, 1, s, n) ||
                    check(g, i, j, 1, -1, s, n))
                    count++;
        return count;
    }

    private boolean check(char[][] g, int x, int y, int dx, int dy, char s, int n) {
        for (int k = 0; k < n; k++) {
            int nx = x + k * dx;
            int ny = y + k * dy;
            if (nx < 0 || ny < 0 || nx >= g.length || ny >= g[0].length || g[nx][ny] != s)
                return false;
        }
        return true;
    }

    private int ligneLibre(char[][] g, int col) {
        for (int i = g.length - 1; i >= 0; i--)
            if (g[i][col] == ' ') return i;
        return -1;
    }

    private boolean victoire(char[][] g, char s) {
        return compterAlignements(g, s, 4) > 0;
    }

    private char[][] copierGrille(char[][] g) {
        char[][] copie = new char[g.length][g[0].length];
        for (int i = 0; i < g.length; i++)
            copie[i] = g[i].clone();
        return copie;
    }
}
