package moteur;

public class JoueurHumain extends Joueur {

    private LectureEntree lecture;

    public JoueurHumain(String nom, char symbole, LectureEntree lecture) {
        super(nom, symbole);
        this.lecture = lecture;
    }

    @Override
    public String jouer(Plateau plateau) {
        return lecture.lireAction(this);
    }
}
