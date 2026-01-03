package moteur;

import java.io.Serializable;
import java.util.List;
public abstract class EtatJeu implements Serializable {
    private static final long serialVersionUID = 1L;

    /** Le plateau de jeu sur lequel se déroule la partie */
    protected Plateau plateau;
    public EtatJeu(Plateau plateau) {
        this.plateau = plateau;
    }
    public Plateau obtenirPlateau() {
        return plateau;
    }
    public abstract void mettreAJourEtat(Position position, char symbole);
    public abstract boolean estPartieTerminee();
    public abstract Joueur obtenirGagnant();
    public abstract boolean estPartieNulle();
    public abstract List<Position> obtenirPositionsGagnantes();

}