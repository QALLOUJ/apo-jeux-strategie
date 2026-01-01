package moteur;

import java.io.Serializable;

/**
 * Classe abstraite représentant une position sur un plateau de jeu.
 * Chaque jeu spécifique doit implémenter sa propre classe de position.
 * 
 * @author Nouha
 * @version 1.0
 * @since Java 21
 */
public abstract class Position implements Serializable{
    private static final long serialVersionUID = 1L;


    /**
     * Vérifie si la position est valide pour le jeu concerné.
     * Une position valide dépend des règles spécifiques de chaque jeu.
     * 
     * @return true si la position est valide, false sinon
     */
    public abstract boolean estValide();
    
    /**
     * Deux positions sont égales si elles représentent le même emplacement
     * sur le plateau de jeu.
     * 
     * @param autrePos la position à comparer avec celle-ci
     * @return true si les positions sont égales, false sinon
     */
    public abstract boolean equals(Position autrePos);
    
    /**
     * Retourne une représentation textuelle de la position.
     * Cette méthode est utile pour l'affichage et le débogage.
     * 
     * @return une chaîne de caractères représentant la position
     */
    @Override
    public abstract String toString();
}