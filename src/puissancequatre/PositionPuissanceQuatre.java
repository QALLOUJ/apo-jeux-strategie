package puissancequatre;

import moteur.Position;

/**
 * Représente une position (un coup) pour le jeu Puissance 4.
 * Ici une position = une colonne choisie par le joueur (1 → 7 pour l'utilisateur,
 * stockée sous forme 1-7, avec une méthode getColonneIndex() pour obtenir 0-6).
 */
public class PositionPuissanceQuatre extends Position {

    private final int colonne; // Stocke 1-7

    public PositionPuissanceQuatre(int colonne) {
        // Validation : l'utilisateur doit entrer 1-7
        if (colonne < 1 || colonne > 7) {
            throw new IllegalArgumentException("Colonne doit être entre 1 et 7");
        }
        this.colonne = colonne; // Stocke 1-7
    }

    /**
     * Retourne la colonne choisie (1-7) pour l'affichage
     */
    public int getColonne() {
        return colonne; // Retourne 1-7
    }

    /**
     * Retourne l'index de la colonne (0-6) pour les tableaux
     */
    public int getColonneIndex() {
        return colonne - 1; // Convertit 1-7 en 0-6
    }

    /**
     * Une position est valide si la colonne est entre 1 et 7
     */
    @Override
    public boolean estValide() {
        return colonne >= 1 && colonne <= 7;
    }

    @Override
    public boolean equals(Position autrePos) {
        if (!(autrePos instanceof PositionPuissanceQuatre)) return false;
        PositionPuissanceQuatre p = (PositionPuissanceQuatre) autrePos;
        return this.colonne == p.colonne;
    }

    @Override
    public String toString() {
        return "Colonne " + colonne; // Affiche 1-7
    }
}