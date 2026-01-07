package puissancequatre;

import moteur.*;

/**
 * Moteur de jeu spécifique pour le jeu Puissance 4.
 */
public class MoteurPuissanceQuatre extends MoteurDeJeu {

    /**
     * Nombre de colonnes du plateau de Puissance 4.
     * Un plateau standard de Puissance 4 possède 7 colonnes numérotées de 1 à 7.
     */
    private static final int COLONNES = 7;


    public MoteurPuissanceQuatre(Joueur joueur1, Joueur joueur2,
                                 Affichage affichage, LectureEntree lectureEntree) {
        super(joueur1, joueur2, affichage, lectureEntree);
    }

    /**
     * Initialise l'état du jeu Puissance 4.
     */
    @Override
    protected void initialiserEtatJeu() {
        PlateauPuissanceQuatre plateau = new PlateauPuissanceQuatre();
        this.etatJeu = new EtatPuissanceQuatre(plateau, joueurs);
    }

    /**
     * Vérifie si l'action saisie par le joueur est valide.
     */
    @Override
    protected boolean estActionValide(String action) {
        try {
            int colUser = Integer.parseInt(action.trim()); // 1..7

            // Vérifier que le numéro de colonne est dans les limites
            if (colUser < 1 || colUser > COLONNES) return false;

            // Récupérer le plateau spécifique au Puissance 4
            PlateauPuissanceQuatre plateau =
                    (PlateauPuissanceQuatre) etatJeu.obtenirPlateau();

            // Vérifier que la colonne n'est pas pleine
            return !plateau.estColonnePleine(colUser);

        } catch (NumberFormatException e) {
            // L'action n'est pas un nombre valide
            return false;
        }
    }

    /**
     * Analyse l'action du joueur et la convertit en position finale sur le plateau.
     */
    @Override
    protected Position analyserAction(String action) {

        int colUser = Integer.parseInt(action.trim()); // 1..7

        // Récupérer le plateau spécifique au Puissance 4
        PlateauPuissanceQuatre plateau =
                (PlateauPuissanceQuatre) etatJeu.obtenirPlateau();

        // Calculer la ligne où le jeton va tomber (gravité)
        int ligne = plateau.obtenirPositionSommet(colUser);

        // Retourner la position finale (ligne + 1 car indexation commence à 1)
        return new PositionPuissanceQuatre(ligne + 1, colUser);
    }
}