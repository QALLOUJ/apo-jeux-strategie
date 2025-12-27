package tictactoe;

import moteur.*;

/**
 * Moteur de jeu spécifique au Tic-Tac-Toe.
 */
public class MoteurTicTacToe extends MoteurDeJeu {
    private static final int TAILLE = 3;
    private static final int LONGUEUR_GAGNANTE = 3;

    /**
     * Constructeur du moteur Tic-Tac-Toe.
     */
    public MoteurTicTacToe(Joueur joueur1, Joueur joueur2,
                           Affichage affichage, LectureEntree lectureEntree) {
        super(joueur1, joueur2, affichage, lectureEntree);
    }

    @Override
    protected void initialiserEtatJeu() {
        PlateauTicTacToe plateau = new PlateauTicTacToe();
        this.etatJeu = new EtatTicTacToe(plateau, joueurs, LONGUEUR_GAGNANTE);
    }

    @Override
    protected boolean estActionValide(String action) {
        // Vérifier que c'est un nombre
        try {
            int libelle = Integer.parseInt(action.trim());

            // Vérifier que c'est entre 1 et 9
            if (libelle < 1 || libelle > 9) {
                return false;
            }

            // Créer la position et vérifier si la case est vide
            PositionTicTacToe position = new PositionTicTacToe(libelle);
            return etatJeu.obtenirPlateau().estVide(position);

        } catch (NumberFormatException e) {
            return false;
        }
    }

    @Override
    protected Position analyserAction(String action) {
        int libelle = Integer.parseInt(action.trim());
        return new PositionTicTacToe(libelle);
    }
}