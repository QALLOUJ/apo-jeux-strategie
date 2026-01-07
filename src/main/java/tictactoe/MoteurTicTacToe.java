package tictactoe;

import moteur.*;

/**
 * Moteur de jeu spécifique pour le Tic-Tac-Toe (Morpion).
 */
public class MoteurTicTacToe extends MoteurDeJeu {

    /**
     * Taille du plateau de Tic-Tac-Toe (grille 3×3).
     */
    private static final int TAILLE = 3;

    /**
     * Nombre de symboles à aligner pour gagner.
     */
    private static final int LONGUEUR_GAGNANTE = 3;

    /**
     * Construit un nouveau moteur de jeu Tic-Tac-Toe.
     */
    public MoteurTicTacToe(Joueur joueur1, Joueur joueur2,
                           Affichage affichage, LectureEntree lectureEntree) {
        super(joueur1, joueur2, affichage, lectureEntree);
    }

    /**
     * Initialise l'état du jeu Tic-Tac-Toe.
     */
    @Override
    protected void initialiserEtatJeu() {
        PlateauTicTacToe plateau = new PlateauTicTacToe();
        this.etatJeu = new EtatTicTacToe(plateau, joueurs);
    }

    /**
     * Vérifie si l'action saisie par le joueur est valide.
     */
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
            // L'action n'est pas un nombre valide
            return false;
        }
    }

    /**
     * Analyse l'action du joueur et la convertit en position sur le plateau.
     */
    @Override
    protected Position analyserAction(String action) {
        int libelle = Integer.parseInt(action.trim());
        return new PositionTicTacToe(libelle);
    }
}