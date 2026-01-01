package moteur;

import java.io.Serializable;

/**
 * Représente un joueur IA
 */
public class JoueurIA extends Joueur implements Serializable {
    private static final long serialVersionUID = 1L;

    private StrategicIA strategie;

    public JoueurIA(String nom, char symbole, StrategicIA strategie) {
        super(nom, symbole);
        this.strategie = strategie;
    }

    @Override
    public String jouer(Plateau plateau) {
        return strategie.choisirAction(plateau, this);
    }

    @Override
    public String toString() {
        return super.toString();
    }
}