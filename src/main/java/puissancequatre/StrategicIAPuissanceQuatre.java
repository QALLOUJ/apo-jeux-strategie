package puissancequatre;

import moteur.*;

import java.io.Serializable;
import java.util.*;

/**
 * Classe StrategicIAPuissanceQuatre - Stratégie IA pour Puissance 4.
 * Utilise l'algorithme Minimax avec profondeur 2 pour choisir les meilleurs coups.
 */
public class StrategicIAPuissanceQuatre extends StrategicIA implements Serializable {

    private static final int PROFONDEUR = 2;
    private final Random random = new Random();

    /**
     * Choisit la meilleure colonne en utilisant Minimax.
     * @param plateau Le plateau de Puissance 4
     * @param ia Le joueur IA
     * @return La colonne choisie (1-7)
     */
    @Override
    public String choisirAction(Plateau plateau, Joueur ia) {

        PlateauPuissanceQuatre p = (PlateauPuissanceQuatre) plateau;
        char[][] grille = p.getGrille();

        char moi = ia.getSymbole();
        char adv = (moi == 'X') ? 'O' : 'X';

        int meilleurScore = Integer.MIN_VALUE;
        List<Integer> meilleursCoups = new ArrayList<>();

        // Évaluer chaque colonne possible
        for (int col = 0; col < p.getColonnes(); col++) {
            int ligne = ligneLibre(grille, col);
            if (ligne == -1) continue;

            // Simuler le coup
            char[][] copie = copierGrille(grille);
            copie[ligne][col] = moi;

            // Évaluer avec Minimax
            int score = minimax(copie, PROFONDEUR - 1, false, moi, adv);

            // Garder les meilleurs coups
            if (score > meilleurScore) {
                meilleurScore = score;
                meilleursCoups.clear();
                meilleursCoups.add(col);
            } else if (score == meilleurScore) {
                meilleursCoups.add(col);
            }
        }

        // Choisir aléatoirement parmi les meilleurs coups
        int choix = meilleursCoups.get(random.nextInt(meilleursCoups.size()));
        return String.valueOf(choix + 1); // Convertir 0-6 en 1-7
    }

    // ================= MINIMAX =================

    /**
     * Algorithme Minimax pour évaluer les positions.
     * @param g La grille à évaluer
     * @param profondeur La profondeur de recherche restante
     * @param max true pour maximiser, false pour minimiser
     * @param moi Le symbole de l'IA
     * @param adv Le symbole de l'adversaire
     * @return Le score de la position
     */
    private int minimax(char[][] g, int profondeur, boolean max, char moi, char adv) {

        // Cas terminaux
        if (victoire(g, moi)) return 100;
        if (victoire(g, adv)) return -100;
        if (profondeur == 0) return evaluation(g, moi, adv);

        int meilleur = max ? Integer.MIN_VALUE : Integer.MAX_VALUE;

        // Tester chaque colonne possible
        for (int col = 0; col < g[0].length; col++) {
            int ligne = ligneLibre(g, col);
            if (ligne == -1) continue;

            // Simuler le coup
            char[][] copie = copierGrille(g);
            copie[ligne][col] = max ? moi : adv;

            // Appel récursif
            int score = minimax(copie, profondeur - 1, !max, moi, adv);

            // Mettre à jour le meilleur score
            meilleur = max ? Math.max(meilleur, score) : Math.min(meilleur, score);
        }

        return meilleur;
    }

    // ================= OUTILS =================

    /**
     * Évalue une position en fonction des alignements des joueurs.
     * @param g La grille
     * @param moi Le symbole de l'IA
     * @param adv Le symbole de l'adversaire
     * @return Le score de la position
     */
    private int evaluation(char[][] g, char moi, char adv) {
        int score = 0;
        score += compterAlignements(g, moi, 3) * 10;
        score += compterAlignements(g, moi, 2) * 3;
        score -= compterAlignements(g, adv, 3) * 12;
        return score;
    }

    /**
     * Compte les alignements de n symboles consécutifs.
     * @param g La grille
     * @param s Le symbole à chercher
     * @param n La longueur d'alignement
     * @return Le nombre d'alignements de longueur n
     */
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

    /**
     * Vérifie s'il y a n symboles consécutifs dans une direction.
     * @param g La grille
     * @param x, y Position de départ
     * @param dx, dy Direction de recherche
     * @param s Le symbole à chercher
     * @param n La longueur
     * @return true s'il y a n symboles alignés
     */
    private boolean check(char[][] g, int x, int y, int dx, int dy, char s, int n) {
        for (int k = 0; k < n; k++) {
            int nx = x + k * dx;
            int ny = y + k * dy;
            if (nx < 0 || ny < 0 || nx >= g.length || ny >= g[0].length || g[nx][ny] != s)
                return false;
        }
        return true;
    }

    /**
     * Trouve la ligne où tomberait un pion dans une colonne.
     * @param g La grille
     * @param col L'indice de colonne (0-6)
     * @return L'indice de ligne, ou -1 si colonne pleine
     */
    private int ligneLibre(char[][] g, int col) {
        for (int i = g.length - 1; i >= 0; i--)
            if (g[i][col] == ' ') return i;
        return -1;
    }

    /**
     * Vérifie si un joueur a gagné.
     * @param g La grille
     * @param s Le symbole du joueur
     * @return true si 4 symboles alignés
     */
    private boolean victoire(char[][] g, char s) {
        return compterAlignements(g, s, 4) > 0;
    }

    /**
     * Crée une copie de la grille.
     * @param g La grille à copier
     * @return Une copie indépendante de la grille
     */
    private char[][] copierGrille(char[][] g) {
        char[][] copie = new char[g.length][g[0].length];
        for (int i = 0; i < g.length; i++)
            copie[i] = g[i].clone();
        return copie;
    }
}