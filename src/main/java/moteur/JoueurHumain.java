package moteur;

import java.io.Serializable;

/**
 * Représente un joueur humain
 */
public class JoueurHumain extends Joueur implements Serializable {
    private static final long serialVersionUID = 1L;

    private transient LectureEntree lectureEntree;

    public JoueurHumain(String nom, char symbole, LectureEntree lectureEntree) {
        super(nom, symbole);
        this.lectureEntree = lectureEntree;
    }

    public void setLectureEntree(LectureEntree lectureEntree) {
        this.lectureEntree = lectureEntree;
    }

    public void nettoyerTransient() {
        this.lectureEntree = null;
    }

    /**
     * Boucle de saisie + confirmation du coup
     */
    @Override
    public String jouer(Plateau plateau) {

        if (lectureEntree == null) {
            throw new IllegalStateException("LectureEntree non initialisée");
        }

        while (true) {
            //  Demande du coup
            String action = lectureEntree.lireAction(this);

            //  Demande de confirmation
            if (lectureEntree instanceof terminal.LectureEntreeTerminal let) {
                if (let.confirmerCoup()) {
                    return action; // coup validé
                }
            } else {
                // autre type d'entrée → validation directe
                return action;
            }
        }
    }

    @Override
    public String toString() {
        return super.toString();
    }
}
