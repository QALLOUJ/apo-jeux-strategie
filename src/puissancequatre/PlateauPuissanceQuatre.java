package puissancequatre;

import moteur.Plateau;
import moteur.Position;
import java.util.ArrayList;
import java.util.List;

/**
 * Implémentation concrète du plateau pour le jeu du puissance-quatre.
 *
 * Le plateau est une grille 6x7 où les pions tombent par gravité.
 * Les actions sont représentées par les numéros de colonnes 1 à 7.
 */
public class PlateauPuissanceQuatre implements Plateau {

    private static final int LIGNES = 6;
    private static final int COLONNES = 7;
    private static final int GAGNANT_ALIGNEMENT = 4;

    private char[][] grille;
    private int lignes;
    private int colonnes;

    /**
     * Constructeur du plateau puissance-quatre.
     * Initialise une grille 6x7 vide.
     */
    public PlateauPuissanceQuatre() {
        this.lignes = LIGNES;
        this.colonnes = COLONNES;
        this.grille = new char[lignes][colonnes];
        reinitialiser();
    }

    @Override
    public boolean estVide(Position position) {
        PositionPuissanceQuatre pos = (PositionPuissanceQuatre) position;
        int colonne = pos.getColonne();

        // Vérifier que la colonne existe et n'est pas pleine
        if (colonne < 1 || colonne > colonnes) {
            return false;
        }

        return !estColonnePleine(colonne);
    }

    @Override
    public void placerPion(Position position, char symboleJoueur) {
        PositionPuissanceQuatre pos = (PositionPuissanceQuatre) position;
        int colonne = pos.getColonne();

        if (!estVide(position)) {
            throw new IllegalArgumentException("Position invalide : colonne " + colonne + " pleine");
        }

        // Placer le pion au sommet de la pile (gravité)
        int ligne = obtenirPositionSommet(colonne);
        grille[ligne][colonne - 1] = symboleJoueur;
    }

    @Override
    public boolean estPlein() {
        for (int colonne = 1; colonne <= colonnes; colonne++) {
            if (!estColonnePleine(colonne)) {
                return false;
            }
        }
        return true;
    }

    @Override
    public String obtenirRepresentation() {
        StringBuilder sb = new StringBuilder();

        // Afficher le plateau (6 lignes)
        for (int i = 0; i < lignes; i++) {
            sb.append("| ");
            for (int j = 0; j < colonnes; j++) {
                char cellule = grille[i][j];
                if (cellule == ' ') {
                    sb.append(" ");
                } else {
                    sb.append(cellule);
                }
                sb.append(" ");
            }
            sb.append("|\n");
        }

        // Afficher la ligne des numéros de colonnes
        sb.append("| ");
        for (int j = 1; j <= colonnes; j++) {
            sb.append(j).append(" ");
        }
        sb.append("|");

        return sb.toString();
    }

    /**
     * Vérifie si une colonne est complètement remplie.
     *
     * @param colonne Le numéro de la colonne (1 à 7)
     * @return true si la colonne est pleine, false sinon
     */
    public boolean estColonnePleine(int colonne) {
        if (colonne < 1 || colonne > colonnes) {
            return false;
        }
        return grille[0][colonne - 1] != ' ';
    }

    /**
     * Retourne la position (ligne) du sommet de la pile dans une colonne.
     * Le sommet est la première case vide en partant du haut.
     *
     * @param colonne Le numéro de la colonne (1 à 7)
     * @return La ligne du sommet de la pile (0 à 5)
     */
    public int obtenirPositionSommet(int colonne) {
        for (int i = 0; i < lignes; i++) {
            if (grille[i][colonne - 1] == ' ') {
                return i;
            }
        }
        return -1; // Colonne pleine
    }

    /**
     * Vérifie s'il y a une victoire pour un symbole donné.
     * Retourne la liste des positions formant l'alignement gagnant.
     *
     * @param symbole Le symbole à vérifier ('X' ou 'O')
     * @return Une liste contenant les positions de l'alignement gagnant,
     *         ou une liste vide s'il n'y a pas de victoire
     */
    public List<Position> verifierVictoire(char symbole) {
        List<Position> alignement = new ArrayList<>();

        // Vérifier les lignes
        for (int i = 0; i < lignes; i++) {
            for (int j = 0; j <= colonnes - GAGNANT_ALIGNEMENT; j++) {
                if (verifierAlignement(i, j, 0, 1, symbole, alignement)) {
                    return alignement;
                }
            }
        }

        // Vérifier les colonnes
        for (int j = 0; j < colonnes; j++) {
            for (int i = 0; i <= lignes - GAGNANT_ALIGNEMENT; i++) {
                if (verifierAlignement(i, j, 1, 0, symbole, alignement)) {
                    return alignement;
                }
            }
        }

        // Vérifier les diagonales (bas-gauche vers haut-droite)
        for (int i = GAGNANT_ALIGNEMENT - 1; i < lignes; i++) {
            for (int j = 0; j <= colonnes - GAGNANT_ALIGNEMENT; j++) {
                if (verifierAlignement(i, j, -1, 1, symbole, alignement)) {
                    return alignement;
                }
            }
        }

        // Vérifier les diagonales (haut-gauche vers bas-droite)
        for (int i = 0; i <= lignes - GAGNANT_ALIGNEMENT; i++) {
            for (int j = 0; j <= colonnes - GAGNANT_ALIGNEMENT; j++) {
                if (verifierAlignement(i, j, 1, 1, symbole, alignement)) {
                    return alignement;
                }
            }
        }

        return alignement;
    }

    /**
     * Vérifie s'il y a un alignement gagnant à partir de la position (ligne, colonne).
     *
     * @param ligne La ligne de départ
     * @param colonne La colonne de départ
     * @param deltaLigne Direction verticale (-1, 0 ou 1)
     * @param deltaColonne Direction horizontale (-1, 0 ou 1)
     * @param symbole Le symbole à vérifier
     * @param alignement Liste pour stocker les positions de l'alignement
     * @return true s'il y a 4 pions identiques dans la direction spécifiée
     */
    private boolean verifierAlignement(int ligne, int colonne, int deltaLigne,
                                       int deltaColonne, char symbole, List<Position> alignement) {
        if (grille[ligne][colonne] != symbole) {
            return false;
        }

        alignement.clear();

        for (int i = 0; i < GAGNANT_ALIGNEMENT; i++) {
            int nouvelleLigne = ligne + i * deltaLigne;
            int nouvelleColonne = colonne + i * deltaColonne;

            if (nouvelleLigne < 0 || nouvelleLigne >= lignes ||
                    nouvelleColonne < 0 || nouvelleColonne >= colonnes ||
                    grille[nouvelleLigne][nouvelleColonne] != symbole) {
                return false;
            }

            alignement.add(new PlateauPuissanceQuatre(nouvelleColonne + 1));
        }

        return true;
    }

    /**
     * Réinitialise le plateau à son état initial (vide).
     */
    private void reinitialiser() {
        for (int i = 0; i < lignes; i++) {
            for (int j = 0; j < colonnes; j++) {
                grille[i][j] = ' ';
            }
        }
    }
}