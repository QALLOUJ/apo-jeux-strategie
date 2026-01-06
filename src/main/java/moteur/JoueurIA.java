package moteur;

import java.io.Serializable;

/**
 * Classe JoueurIA - Représente un joueur contrôlé par l'Intelligence Artificielle.
 * Délègue le choix du coup à une stratégie IA.
 */
public class JoueurIA extends Joueur implements Serializable {
    private static final long serialVersionUID = 1L;

    private StrategicIA strategie;

    /**
     * Constructeur - Initialise un joueur IA avec une stratégie.
     * @param nom Le nom du joueur IA
     * @param symbole Le symbole du joueur (X ou O)
     * @param strategie L'algorithme IA pour choisir les coups
     */
    public JoueurIA(String nom, char symbole, StrategicIA strategie) {
        super(nom, symbole);
        this.strategie = strategie;
    }

    /**
     * Demande à la stratégie IA de choisir un coup.
     * @param plateau Le plateau de jeu
     * @return L'action (coup) choisie par l'IA
     */
    @Override
    public String jouer(Plateau plateau) {
        return strategie.choisirAction(plateau, this);
    }

    /**
     * Retourne la représentation textuelle du joueur.
     * @return La chaîne du joueur parent
     */
    @Override
    public String toString() {
        return super.toString();
    }
}