package puissancequatre;

import moteur.*;

/**
 * Moteur de jeu spécifique au Puissance-Quatre.
 */
public class MoteurPuissanceQuatre extends MoteurDeJeu {
    private static final int LIGNES = 6;
    private static final int COLONNES = 7;
    private static final int LONGUEUR_GAGNANTE = 4;

    /**
     * Constructeur du moteur Puissance-Quatre.
     */
    public MoteurPuissanceQuatre(Joueur joueur1, Joueur joueur2,
                                 Affichage affichage, LectureEntree lectureEntree) {
        super(joueur1, joueur2, affichage, lectureEntree);
    }

    @Override
    protected void initialiserEtatJeu() {
        PlateauPuissanceQuatre plateau = new PlateauPuissanceQuatre();
        this.etatJeu = new EtatPuissanceQuatre(plateau, joueurs, LONGUEUR_GAGNANTE);
    }

    @Override
    protected boolean estActionValide(String action) {
        try {
            int colonne = Integer.parseInt(action.trim());

            // Vérifier que c'est entre 1 et 7
            if (colonne < 1 || colonne > COLONNES) {
                return false;
            }

            // Vérifier que la colonne n'est pas pleine
            PlateauPuissanceQuatre plateau = (PlateauPuissanceQuatre) etatJeu.obtenirPlateau();
            return !plateau.estColonnePleine(colonne - 1); // -1 car l'index commence à 0

        } catch (NumberFormatException e) {
            return false;
        }
    }

    @Override
    protected Position analyserAction(String action) {
        int colonne = Integer.parseInt(action.trim());
        return new PositionPuissanceQuatre(colonne - 1); // -1 car l'index commence à 0
    }
}