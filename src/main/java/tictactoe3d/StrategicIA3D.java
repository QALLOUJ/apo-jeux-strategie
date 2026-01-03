package tictactoe3d;

import moteur.Plateau;
import moteur.StrategicIA;
import moteur.Joueur;
import java.io.Serializable;

/**
 * Stratégie IA pour Tic Tac Toe 3D
 */
public class StrategicIA3D extends StrategicIA implements Serializable {
    private static final long serialVersionUID = 1L;

    @Override
    public String choisirAction(Plateau plateau, Joueur joueur) {
        Plateau3D p3d = (Plateau3D) plateau;

        // Essayer de gagner
        for (char niv = 'a'; niv <= 'c'; niv++) {
            for (int pos = 1; pos <= 9; pos++) {
                Position3D pos3d = new Position3D(niv, pos);
                if (p3d.estVide(pos3d)) {
                    p3d.placerSymbole(pos3d, joueur.getSymbole());
                    if (verifierGain(p3d, joueur.getSymbole())) {
                        p3d.placerSymbole(pos3d, ' ');
                        return "" + niv + pos;
                    }
                    p3d.placerSymbole(pos3d, ' ');
                }
            }
        }

        // Bloquer l'adversaire
        char adversaire = joueur.getSymbole() == 'X' ? 'O' : 'X';
        for (char niv = 'a'; niv <= 'c'; niv++) {
            for (int pos = 1; pos <= 9; pos++) {
                Position3D pos3d = new Position3D(niv, pos);
                if (p3d.estVide(pos3d)) {
                    p3d.placerSymbole(pos3d, adversaire);
                    if (verifierGain(p3d, adversaire)) {
                        p3d.placerSymbole(pos3d, ' ');
                        return "" + niv + pos;
                    }
                    p3d.placerSymbole(pos3d, ' ');
                }
            }
        }

        // Centre si disponible
        Position3D centre = new Position3D('b', 5);
        if (p3d.estVide(centre)) {
            return "b5";
        }

        // Position aléatoire
        for (char niv = 'a'; niv <= 'c'; niv++) {
            for (int pos = 1; pos <= 9; pos++) {
                Position3D pos3d = new Position3D(niv, pos);
                if (p3d.estVide(pos3d)) {
                    return "" + niv + pos;
                }
            }
        }

        return "a1";
    }

    /**
     * Vérifie si une victoire existe pour un symbole donné
     */
    private boolean verifierGain(Plateau3D p3d, char symbole) {
        char[][][] grille = p3d.getGrille();

        // Lignes dans chaque niveau
        for (int n = 0; n < 3; n++) {
            for (int l = 0; l < 3; l++) {
                if (grille[n][l][0] == symbole && grille[n][l][1] == symbole && grille[n][l][2] == symbole)
                    return true;
            }
        }

        // Colonnes dans chaque niveau
        for (int n = 0; n < 3; n++) {
            for (int c = 0; c < 3; c++) {
                if (grille[n][0][c] == symbole && grille[n][1][c] == symbole && grille[n][2][c] == symbole)
                    return true;
            }
        }

        // Diagonales dans chaque niveau
        for (int n = 0; n < 3; n++) {
            // Diagonale principale
            if (grille[n][0][0] == symbole && grille[n][1][1] == symbole && grille[n][2][2] == symbole)
                return true;
            // Diagonale secondaire
            if (grille[n][0][2] == symbole && grille[n][1][1] == symbole && grille[n][2][0] == symbole)
                return true;
        }

        // Verticaux (traversant niveaux - même ligne, même colonne)
        for (int l = 0; l < 3; l++) {
            for (int c = 0; c < 3; c++) {
                if (grille[0][l][c] == symbole && grille[1][l][c] == symbole && grille[2][l][c] == symbole)
                    return true;
            }
        }

        // Diagonales 3D traversant les niveaux
        // Diagonale 1: (0,0,0) -> (1,1,1) -> (2,2,2)
        if (grille[0][0][0] == symbole && grille[1][1][1] == symbole && grille[2][2][2] == symbole)
            return true;

        // Diagonale 2: (0,0,2) -> (1,1,1) -> (2,2,0)
        if (grille[0][0][2] == symbole && grille[1][1][1] == symbole && grille[2][2][0] == symbole)
            return true;

        // Diagonale 3: (0,2,0) -> (1,1,1) -> (2,0,2)
        if (grille[0][2][0] == symbole && grille[1][1][1] == symbole && grille[2][0][2] == symbole)
            return true;

        // Diagonale 4: (0,2,2) -> (1,1,1) -> (2,0,0)
        if (grille[0][2][2] == symbole && grille[1][1][1] == symbole && grille[2][0][0] == symbole)
            return true;

        // Diagonales dans les plans YZ (même ligne)
        for (int l = 0; l < 3; l++) {
            // Principal
            if (grille[0][l][0] == symbole && grille[1][l][1] == symbole && grille[2][l][2] == symbole)
                return true;
            // Secondaire
            if (grille[0][l][2] == symbole && grille[1][l][1] == symbole && grille[2][l][0] == symbole)
                return true;
        }

        // Diagonales dans les plans XZ (même colonne)
        for (int c = 0; c < 3; c++) {
            // Principal
            if (grille[0][0][c] == symbole && grille[1][1][c] == symbole && grille[2][2][c] == symbole)
                return true;
            // Secondaire
            if (grille[0][2][c] == symbole && grille[1][1][c] == symbole && grille[2][0][c] == symbole)
                return true;
        }

        return false;
    }
}