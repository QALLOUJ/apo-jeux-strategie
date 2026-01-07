package tictactoe3d;

import moteur.*;

/**
 * Moteur de jeu spécifique pour le Tic-Tac-Toe 3D (Morpion en trois dimensions).
 * */
public class MoteurTicTacToe3D extends MoteurDeJeu {


    private static final long serialVersionUID = 1L;

    /**
     * Construit un nouveau moteur de jeu Tic-Tac-Toe 3D.
     * Initialise le moteur avec deux joueurs, une interface d'affichage
     * et une interface de lecture des entrées utilisateur. Le joueur 1
     * joue généralement avec le symbole 'X' et commence la partie.
     */
    public MoteurTicTacToe3D(Joueur joueur1, Joueur joueur2,
                             Affichage affichage, LectureEntree lectureEntree) {
        super(joueur1, joueur2, affichage, lectureEntree);
    }

    /**
     * Initialise l'état du jeu Tic-Tac-Toe 3D.
     */
    @Override
    protected void initialiserEtatJeu() {
        Plateau3D plateau = new Plateau3D();
        plateau.initialiser();
        etatJeu = new EtatTicTacToe3D(plateau, joueurs);
    }

    /**
     * Vérifie si l'action saisie par le joueur est valide.
     */
    @Override
    protected boolean estActionValide(String action) {
        // Vérifier que l'action n'est pas null et a exactement 2 caractères
        if (action == null || action.length() != 2) return false;

        // Vérifier que le premier caractère est un niveau valide (a, b ou c)
        char niveau = action.charAt(0);
        if (niveau < 'a' || niveau > 'c') return false;

        // Vérifier que le deuxième caractère est une position valide (1 à 9)
        char posChar = action.charAt(1);
        if (posChar < '1' || posChar > '9') return false;

        return true;
    }

    /**
     * Analyse l'action du joueur et la convertit en position 3D sur le plateau.
     */
    @Override
    protected Position analyserAction(String action) {
        // Extraire le niveau (premier caractère : 'a', 'b' ou 'c')
        char niveau = action.charAt(0);

        // Extraire et convertir la position (deuxième caractère : '1' à '9')
        int position = Integer.parseInt(String.valueOf(action.charAt(1)));

        // Créer et retourner la position 3D
        return new Position3D(niveau, position);
    }
}