package tictactoe;

import moteur.*;

import java.io.Serializable;

/**
 * Classe StrategicIATicTacToe - Stratégie IA pour Tic-Tac-Toe.
 * Utilise l'algorithme Minimax pour trouver le coup optimal.
 */
public class StrategicIATicTacToe extends StrategicIA implements Serializable {

    /**
     * Choisit le meilleur coup en utilisant Minimax.
     * @param plateau Le plateau de Tic-Tac-Toe
     * @param ia Le joueur IA
     * @return La position choisie (1-9)
     */
    @Override
    public String choisirAction(Plateau plateau, Joueur ia) {
        PlateauTicTacToe p = (PlateauTicTacToe) plateau;
        char[][] grille = copierGrille(p.getGrille());
        int meilleurScore = Integer.MIN_VALUE;
        int meilleurCoup = -1;

        // Évaluer chaque position possible
        for (int i = 0; i < 9; i++) {
            int l = i / 3;
            int c = i % 3;

            if (grille[l][c] == ' ') {
                // Simuler le coup
                grille[l][c] = ia.getSymbole();
                int score = minimax(grille, false, ia.getSymbole());
                grille[l][c] = ' ';

                // Garder le meilleur
                if (score > meilleurScore) {
                    meilleurScore = score;
                    meilleurCoup = i + 1; // 1..9
                }
            }
        }
        return String.valueOf(meilleurCoup);
    }

    // ================= MINIMAX =================

    /**
     * Algorithme Minimax pour Tic-Tac-Toe.
     * Évalue toutes les positions possibles jusqu'à la fin.
     * @param grille La grille à évaluer
     * @param isMax true pour maximiser, false pour minimiser
     * @param iaSymbole Le symbole de l'IA
     * @return Le score de la position
     */
    private int minimax(char[][] grille, boolean isMax, char iaSymbole) {
        char humain = (iaSymbole == 'X') ? 'O' : 'X';

        // Cas terminaux
        if (gagne(grille, iaSymbole)) return 10;
        if (gagne(grille, humain)) return -10;
        if (plein(grille)) return 0;

        int best = isMax ? Integer.MIN_VALUE : Integer.MAX_VALUE;

        // Tester chaque position vide
        for (int i = 0; i < 9; i++) {
            int l = i / 3;
            int c = i % 3;

            if (grille[l][c] == ' ') {
                // Simuler le coup
                grille[l][c] = isMax ? iaSymbole : humain;
                int score = minimax(grille, !isMax, iaSymbole);
                grille[l][c] = ' ';

                // Mettre à jour le meilleur score
                best = isMax ? Math.max(best, score) : Math.min(best, score);
            }
        }
        return best;
    }

    // ================= OUTILS =================

    /**
     * Vérifie si la grille est complètement remplie.
     * @param g La grille
     * @return true si aucune case vide
     */
    private boolean plein(char[][] g) {
        for (char[] r : g)
            for (char c : r)
                if (c == ' ') return false;
        return true;
    }

    /**
     * Vérifie si un joueur a gagné.
     * @param g La grille
     * @param s Le symbole du joueur
     * @return true si 3 symboles alignés (ligne, colonne ou diagonale)
     */
    private boolean gagne(char[][] g, char s) {
        // Vérifier les lignes et colonnes
        for (int i = 0; i < 3; i++) {
            if (g[i][0] == s && g[i][1] == s && g[i][2] == s) return true;
            if (g[0][i] == s && g[1][i] == s && g[2][i] == s) return true;
        }
        // Vérifier les diagonales
        return (g[0][0] == s && g[1][1] == s && g[2][2] == s)
                || (g[0][2] == s && g[1][1] == s && g[2][0] == s);
    }

    /**
     * Crée une copie de la grille 3x3.
     * @param g La grille à copier
     * @return Une copie indépendante
     */
    private char[][] copierGrille(char[][] g) {
        char[][] copie = new char[3][3];
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++)
                copie[i][j] = g[i][j];
        return copie;
    }
}