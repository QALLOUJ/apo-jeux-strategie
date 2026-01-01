package moteur;

import java.io.Serializable;
import java.util.List;

/**
 * Classe abstraite représentant l'état d'une partie de jeu.
 * Gère les opérations communes liées à l'état du plateau et aux conditions de fin.
 *
 * @author
 * @version 1.0
 * @since Java 21
 */
public abstract class EtatJeu implements Serializable {
    private static final long serialVersionUID = 1L;

    /** Le plateau de jeu sur lequel se déroule la partie */
    protected Plateau plateau;

    /**
     * Constructeur de l'état du jeu.
     * Initialise l'état avec un plateau de jeu spécifique.
     *
     * @param plateau le plateau de jeu à associer à cet état
     */
    public EtatJeu(Plateau plateau) {
        this.plateau = plateau;
    }

    /**
     * Obtient le plateau de jeu.
     *
     * @return le plateau de jeu
     */
    public Plateau obtenirPlateau() {
        return plateau;
    }

    /**
     * Met à jour l'état du jeu avec une nouvelle action.
     *
     * @param position la position où placer le pion
     * @param symbole le symbole du joueur ('X' ou 'O')
     */
    public abstract void mettreAJourEtat(Position position, char symbole);

    /**
     * Vérifie si la partie est terminée (victoire ou nul).
     *
     * @return true si la partie est terminée, false sinon
     */
    public abstract boolean estPartieTerminee();

    /**
     * Retourne le joueur gagnant s'il y en a un.
     *
     * @return le joueur gagnant, ou null s'il n'y a pas de gagnant
     */
    public abstract Joueur obtenirGagnant();

    /**
     * Vérifie si la partie est nulle.
     *
     * @return true si la partie est nulle, false sinon
     */
    public abstract boolean estPartieNulle();

    /**
     * Retourne les positions formant l'alignement gagnant.
     * Utile pour afficher l'alignement gagnant avec mise en évidence.
     *
     * @return Liste des positions gagnantes (vide si pas de victoire)
     */
    public abstract List<Position> obtenirPositionsGagnantes();

}