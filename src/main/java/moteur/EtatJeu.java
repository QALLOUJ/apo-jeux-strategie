package moteur;

import java.io.Serializable;
import java.util.List;

/**
 * Classe abstraite EtatJeu - Gère l'état et les conditions de fin d'une partie.
 * Fournit le contrat pour la détection des victoires, égalités et mises à jour d'état.
 */
public abstract class EtatJeu implements Serializable {
    private static final long serialVersionUID = 1L;

    /** Le plateau de jeu sur lequel se déroule la partie */
    protected Plateau plateau;

    /**
     * Constructeur - Initialise l'état avec un plateau.
     * @param plateau Le plateau de jeu à gérer
     */
    public EtatJeu(Plateau plateau) {
        this.plateau = plateau;
    }

    /**
     * Retourne le plateau de jeu.
     * @return Le plateau associé à cet état
     */
    public Plateau obtenirPlateau() {
        return plateau;
    }

    /**
     * Met à jour l'état après un coup.
     * @param position La position du coup joué
     * @param symbole Le symbole du joueur
     */
    public abstract void mettreAJourEtat(Position position, char symbole);

    /**
     * Vérifie si la partie est terminée.
     * @return true si victoire ou égalité, false sinon
     */
    public abstract boolean estPartieTerminee();

    /**
     * Retourne le gagnant de la partie.
     * @return Le joueur gagnant, ou null s'il n'y a pas de gagnant
     */
    public abstract Joueur obtenirGagnant();

    /**
     * Vérifie si la partie est nulle (égalité).
     * @return true si match nul, false sinon
     */
    public abstract boolean estPartieNulle();

    /**
     * Retourne les positions formant l'alignement gagnant.
     * @return Liste des positions gagnantes, ou liste vide s'il n'y a pas de victoire
     */
    public abstract List<Position> obtenirPositionsGagnantes();
}