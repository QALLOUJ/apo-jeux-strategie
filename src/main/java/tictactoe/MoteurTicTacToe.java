package tictactoe;

import moteur.*;

/**
 * Moteur de jeu spécifique pour le Tic-Tac-Toe (Morpion).
 * <p>
 * Le Tic-Tac-Toe est un jeu de stratégie classique où deux joueurs s'affrontent
 * sur une grille de 3×3 cases. Les joueurs placent alternativement leur symbole
 * (X ou O) dans les cases vides. Le premier joueur à aligner 3 symboles
 * horizontalement, verticalement ou en diagonale remporte la partie.
 * </p>
 * <p>
 * Cette classe étend {@link MoteurDeJeu} et implémente les règles spécifiques
 * du Tic-Tac-Toe, notamment :
 * <ul>
 *   <li>Grille fixe de 3×3 = 9 cases numérotées de 1 à 9</li>
 *   <li>Validation des coups (case entre 1 et 9 et non occupée)</li>
 *   <li>Conversion du numéro de case en position sur le plateau</li>
 * </ul>
 * </p>
 * <p>
 * <strong>Numérotation des cases :</strong>
 * <pre>
 *   1 | 2 | 3
 *  -----------
 *   4 | 5 | 6
 *  -----------
 *   7 | 8 | 9
 * </pre>
 * </p>
 *
 * @author Votre Nom
 * @version 1.0
 * @see MoteurDeJeu
 * @see PlateauTicTacToe
 * @see EtatTicTacToe
 * @see PositionTicTacToe
 */
public class MoteurTicTacToe extends MoteurDeJeu {

    /**
     * Taille du plateau de Tic-Tac-Toe (grille 3×3).
     * <p>
     * Constante représentant la dimension du plateau carré.
     * </p>
     */
    private static final int TAILLE = 3;

    /**
     * Nombre de symboles à aligner pour gagner.
     * <p>
     * Au Tic-Tac-Toe, il faut aligner exactement 3 symboles identiques
     * pour remporter la partie (horizontalement, verticalement ou en diagonale).
     * </p>
     */
    private static final int LONGUEUR_GAGNANTE = 3;

    /**
     * Construit un nouveau moteur de jeu Tic-Tac-Toe.
     * <p>
     * Initialise le moteur avec deux joueurs, une interface d'affichage
     * et une interface de lecture des entrées utilisateur. Le joueur 1
     * joue généralement avec le symbole 'X' et commence la partie.
     * </p>
     *
     * @param joueur1 Le premier joueur (joue avec 'X' et commence), ne doit pas être null
     * @param joueur2 Le deuxième joueur (joue avec 'O'), ne doit pas être null
     * @param affichage L'interface d'affichage pour communiquer avec l'utilisateur, ne doit pas être null
     * @param lectureEntree L'interface de lecture des actions des joueurs, ne doit pas être null
     * @throws NullPointerException si un des paramètres est null
     */
    public MoteurTicTacToe(Joueur joueur1, Joueur joueur2,
                           Affichage affichage, LectureEntree lectureEntree) {
        super(joueur1, joueur2, affichage, lectureEntree);
    }

    /**
     * Initialise l'état du jeu Tic-Tac-Toe.
     * <p>
     * Crée un nouveau plateau de Tic-Tac-Toe vide (grille 3×3 avec 9 cases)
     * et l'encapsule dans un objet {@link EtatTicTacToe} qui gère
     * l'état complet de la partie (plateau + joueurs).
     * </p>
     * <p>
     * Cette méthode est appelée automatiquement lors du démarrage d'une nouvelle partie
     * par la classe parente {@link MoteurDeJeu}.
     * </p>
     *
     * @see PlateauTicTacToe
     * @see EtatTicTacToe
     */
    @Override
    protected void initialiserEtatJeu() {
        PlateauTicTacToe plateau = new PlateauTicTacToe();
        this.etatJeu = new EtatTicTacToe(plateau, joueurs);
    }

    /**
     * Vérifie si l'action saisie par le joueur est valide.
     * <p>
     * Une action est valide si :
     * <ul>
     *   <li>Elle peut être convertie en un nombre entier</li>
     *   <li>Le numéro de case est compris entre 1 et 9 inclus</li>
     *   <li>La case correspondante n'est pas déjà occupée</li>
     * </ul>
     * </p>
     * <p>
     * <strong>Format attendu :</strong> Un chiffre entre 1 et 9 représentant
     * la case où le joueur souhaite placer son symbole.
     * </p>
     * <p>
     * <strong>Exemple :</strong> "5" pour jouer au centre de la grille.
     * </p>
     *
     * @param action La chaîne de caractères saisie par le joueur représentant
     *               le numéro de la case (entre 1 et 9)
     * @return {@code true} si l'action est valide (case valide et vide),
     *         {@code false} sinon (format incorrect, case invalide ou occupée)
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
     * <p>
     * Convertit le numéro de case (1 à 9) saisi par le joueur en objet
     * {@link PositionTicTacToe} utilisable par le plateau pour placer le symbole.
     * </p>
     * <p>
     * <strong>Mapping des numéros :</strong>
     * <pre>
     *   1 (ligne 0, col 0) | 2 (ligne 0, col 1) | 3 (ligne 0, col 2)
     *   4 (ligne 1, col 0) | 5 (ligne 1, col 1) | 6 (ligne 1, col 2)
     *   7 (ligne 2, col 0) | 8 (ligne 2, col 1) | 9 (ligne 2, col 2)
     * </pre>
     * </p>
     * <p>
     * <strong>Précondition :</strong> Cette méthode suppose que l'action a déjà été
     * validée par {@link #estActionValide(String)} et représente donc un numéro
     * valide entre 1 et 9.
     * </p>
     *
     * @param action La chaîne représentant le numéro de case choisi (entre 1 et 9)
     * @return La position {@link PositionTicTacToe} correspondante sur le plateau
     * @throws NumberFormatException si l'action ne peut pas être convertie en nombre
     *         (ne devrait pas se produire si estActionValide() a été appelé avant)
     * @see PositionTicTacToe
     */
    @Override
    protected Position analyserAction(String action) {
        int libelle = Integer.parseInt(action.trim());
        return new PositionTicTacToe(libelle);
    }
}