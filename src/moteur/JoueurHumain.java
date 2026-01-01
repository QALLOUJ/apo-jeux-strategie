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

    @Override
    public String jouer(Plateau plateau) {
        return lectureEntree.lireAction(this);
    }

    @Override
    public String toString() {
        return super.toString();
    }
}