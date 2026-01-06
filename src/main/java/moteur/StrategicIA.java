package moteur;

import java.io.Serializable;

/**
 * Classe abstraite StrategicIA - Définit le contrat pour les stratégies IA.
 * Les implémentations doivent fournir un algorithme de choix de coup.
 */
public abstract class StrategicIA implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * Choisit l'action (coup) optimale pour l'IA.
     * @param plateau Le plateau de jeu
     * @param ia Le joueur IA qui doit jouer
     * @return L'action (coup) choisie par l'IA
     */
    public abstract String choisirAction(Plateau plateau, Joueur ia);
}