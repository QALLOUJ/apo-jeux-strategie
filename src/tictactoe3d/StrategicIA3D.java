package tictactoe3d;

import moteur.Plateau;
import moteur.StrategicIA;
import moteur.Joueur;
import java.io.Serializable;

/**
 * Stratégie IA simple pour Tic Tac Toe 3D
 */
public class StrategicIA3D extends StrategicIA  implements  Serializable {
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
                    // Vérifier si c'est gagnant
                    if (verifierGain(p3d, joueur.getSymbole())) {
                        p3d.placerSymbole(pos3d, ' '); // Annuler
                        return "" + niv + pos;
                    }
                    p3d.placerSymbole(pos3d, ' '); // Annuler
                }
            }
        }

        // Sinon, bloquer l'adversaire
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

        // Sinon, prendre le centre si disponible
        Position3D centre = new Position3D('b', 5);
        if (p3d.estVide(centre)) {
            return "b5";
        }

        // Sinon, prendre une position aléatoire
        for (char niv = 'a'; niv <= 'c'; niv++) {
            for (int pos = 1; pos <= 9; pos++) {
                Position3D pos3d = new Position3D(niv, pos);
                if (p3d.estVide(pos3d)) {
                    return "" + niv + pos;
                }
            }
        }

        return "a1"; // Ne devrait pas arriver ici
    }

    /**
     * Vérifie simplement si une position serait gagnante
     */
    private boolean verifierGain(Plateau3D p3d, char symbole) {
        char[][][] grille = p3d.getGrille();

        // Lignes, colonnes, diagonales dans chaque niveau
        for (int n = 0; n < 3; n++) {
            for (int l = 0; l < 3; l++) {
                if (grille[n][l][0] == symbole && grille[n][l][1] == symbole && grille[n][l][2] == symbole)
                    return true;
            }
            for (int c = 0; c < 3; c++) {
                if (grille[n][0][c] == symbole && grille[n][1][c] == symbole && grille[n][2][c] == symbole)
                    return true;
            }
            if (grille[n][0][0] == symbole && grille[n][1][1] == symbole && grille[n][2][2] == symbole)
                return true;
            if (grille[n][0][2] == symbole && grille[n][1][1] == symbole && grille[n][2][0] == symbole)
                return true;
        }

        // Verticaux (traversant niveaux)
        for (int l = 0; l < 3; l++) {
            for (int c = 0; c < 3; c++) {
                if (grille[0][l][c] == symbole && grille[1][l][c] == symbole && grille[2][l][c] == symbole)
                    return true;
            }
        }

        return false;
    }
}