package moteur;

import java.io.Serializable;

/**
 * Classe abstraite Position - Représente une position sur un plateau de jeu.
 * Fournit le contrat pour toutes les implémentations de positions.
 */
public abstract class Position implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * Vérifie si la position est valide sur le plateau.
     * @return true si valide, false sinon
     */
    public abstract boolean estValide();

    /**
     * Retourne la représentation textuelle de la position.
     * @return La chaîne de caractères représentant la position
     */
    @Override
    public abstract String toString();
}