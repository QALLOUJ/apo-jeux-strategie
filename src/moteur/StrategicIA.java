package moteur;

import java.io.Serializable;

public abstract class StrategicIA  implements Serializable {
    private static final long serialVersionUID = 1L;
    public abstract String choisirAction(Plateau plateau, Joueur ia);
}
