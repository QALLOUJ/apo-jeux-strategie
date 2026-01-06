package puissancequatre;

import moteur.Position;

/**
 * Classe PositionPuissanceQuatre - Représente une position dans Puissance 4.
 * Une position est définie par une ligne (0-5) et une colonne (0-6).
 */
public class PositionPuissanceQuatre extends Position {
    private static final long serialVersionUID = 1L;

    private final int ligne;    // 0..5
    private final int colonne;  // 0..6

    /**
     * Constructeur - Initialise une position avec ligne et colonne.
     * @param ligne L'indice de ligne (0-5)
     * @param colonne L'indice de colonne (0-6)
     */
    public PositionPuissanceQuatre(int ligne, int colonne) {
        this.ligne = ligne;
        this.colonne = colonne;
    }

    /**
     * Retourne l'indice de ligne.
     * @return L'indice de ligne (0-5)
     */
    public int getLigne() {
        return ligne;
    }

    /**
     * Retourne l'indice de colonne.
     * @return L'indice de colonne (0-6)
     */
    public int getColonne() {
        return colonne;
    }

    /**
     * Vérifie si la position est valide sur le plateau.
     * @return true si ligne (0-5) et colonne (0-6) valides, false sinon
     */
    @Override
    public boolean estValide() {
        return ligne >= 0 && ligne < 6 && colonne >= 0 && colonne < 7;
    }

    /**
     * Retourne la représentation textuelle de la position.
     * Les indices sont convertis en numéros 1-basés pour l'affichage.
     * @return La chaîne "(ligne=X, colonne=Y)" avec indices décalés de +1
     */
    @Override
    public String toString() {
        // Conversion UNIQUEMENT pour affichage
        return "(ligne=" + (ligne + 1) + ", colonne=" + (colonne + 1) + ")";
    }
}