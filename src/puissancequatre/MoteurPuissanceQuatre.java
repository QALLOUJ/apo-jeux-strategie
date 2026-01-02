package puissancequatre;

import moteur.*;

public class MoteurPuissanceQuatre extends MoteurDeJeu {

    private static final int COLONNES = 7;

    public MoteurPuissanceQuatre(Joueur joueur1, Joueur joueur2,
                                 Affichage affichage, LectureEntree lectureEntree) {
        super(joueur1, joueur2, affichage, lectureEntree);
    }

    @Override
    protected void initialiserEtatJeu() {
        PlateauPuissanceQuatre plateau = new PlateauPuissanceQuatre();
        this.etatJeu = new EtatPuissanceQuatre(plateau, joueurs);
    }
    @Override
    protected boolean estActionValide(String action) {
        try {
            int colUser = Integer.parseInt(action.trim()); // 1..7

            if (colUser < 1 || colUser > COLONNES) return false;

            PlateauPuissanceQuatre plateau =
                    (PlateauPuissanceQuatre) etatJeu.obtenirPlateau();


            return !plateau.estColonnePleine(colUser);

        } catch (NumberFormatException e) {
            return false;
        }
    }
    @Override
    protected Position analyserAction(String action) {

        int colUser = Integer.parseInt(action.trim()); // 1..7

        PlateauPuissanceQuatre plateau =
                (PlateauPuissanceQuatre) etatJeu.obtenirPlateau();

        int ligne = plateau.obtenirPositionSommet(colUser);
        return new PositionPuissanceQuatre(ligne + 1, colUser);
    }
}
