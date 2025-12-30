package puissancequatre;

import moteur.Position;

/**
 * Représente une position (un coup) pour le jeu Puissance 4.
 * Ici une position = une colonne choisie par le joueur (1 → 7 pour l'utilisateur,
 * stockée sous forme 1-7, avec une méthode getColonneIndex() pour obtenir 0-6).
 */
public class PositionPuissanceQuatre extends Position {

    private final int colonne; // Stocke 1-7
    private final int ligne;

    public PositionPuissanceQuatre(int ligne, int colonne) {
        this.ligne = ligne;
        if (colonne < 1 || colonne > 7) throw new IllegalArgumentException("Colonne 1-7");
        this.colonne = colonne;
    }

    public int getLigne() { return ligne; }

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
        return colonne;
    }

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