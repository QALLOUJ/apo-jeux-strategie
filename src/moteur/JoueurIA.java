package moteur;

public class JoueurIA extends Joueur {

    private StrategicIA strategie;

    public JoueurIA(String nom, char symbole, StrategicIA strategie) {
        super(nom, symbole);
        this.strategie = strategie;
    }

    @Override
    public String jouer(Plateau plateau) {
        return strategie.choisirAction(plateau, this);
    }
}
