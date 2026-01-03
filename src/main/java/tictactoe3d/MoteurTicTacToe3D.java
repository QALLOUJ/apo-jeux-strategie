package tictactoe3d;

import moteur.*;

/**
 * Moteur du Tic-Tac-Toe 3D
 */
public class MoteurTicTacToe3D extends MoteurDeJeu {
    private static final long serialVersionUID = 1L;

    public MoteurTicTacToe3D(Joueur joueur1, Joueur joueur2,
                             Affichage affichage, LectureEntree lectureEntree) {
        super(joueur1, joueur2, affichage, lectureEntree);
    }

    @Override
    protected void initialiserEtatJeu() {
        Plateau3D plateau = new Plateau3D();
        plateau.initialiser();
        etatJeu = new EtatTicTacToe3D(plateau,joueurs);
    }

    @Override
    protected boolean estActionValide(String action) {
        if (action == null || action.length() != 2) return false;

        char niveau = action.charAt(0);
        if (niveau < 'a' || niveau > 'c') return false;

        char posChar = action.charAt(1);
        if (posChar < '1' || posChar > '9') return false;

        return true;
    }

    @Override
    protected Position analyserAction(String action) {
        char niveau = action.charAt(0);
        int position = Integer.parseInt(String.valueOf(action.charAt(1)));
        return new Position3D(niveau, position);
    }
}