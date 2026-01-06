package tictactoe3d;

import moteur.*;

/**
 * Moteur de jeu spécifique pour le Tic-Tac-Toe 3D (Morpion en trois dimensions).
 * <p>
 * Le Tic-Tac-Toe 3D est une variante du jeu classique où les joueurs s'affrontent
 * sur trois grilles superposées de 3×3 cases chacune, formant un cube de jeu.
 * Les joueurs peuvent aligner leurs symboles non seulement horizontalement,
 * verticalement et en diagonale sur un même niveau, mais aussi à travers
 * les différents niveaux du cube.
 * </p>
 * <p>
 * Cette classe étend {@link MoteurDeJeu} et implémente les règles spécifiques
 * du Tic-Tac-Toe 3D, notamment :
 * <ul>
 *   <li>Structure en 3 niveaux superposés (a, b, c)</li>
 *   <li>Chaque niveau est une grille 3×3 avec 9 cases numérotées de 1 à 9</li>
 *   <li>Validation des coups avec format "niveau + case" (ex: a5, b3, c9)</li>
 *   <li>Possibilités d'alignement en 3D (diagonales traversantes, etc.)</li>
 * </ul>
 * </p>
 * <p>
 * <strong>Structure du plateau 3D :</strong>
 * <pre>
 * Niveau A (bas):     Niveau B (milieu):  Niveau C (haut):
 *   1 | 2 | 3           1 | 2 | 3           1 | 2 | 3
 *  -----------         -----------         -----------
 *   4 | 5 | 6           4 | 5 | 6           4 | 5 | 6
 *  -----------         -----------         -----------
 *   7 | 8 | 9           7 | 8 | 9           7 | 8 | 9
 * </pre>
 * </p>
 * <p>
 * <strong>Format d'entrée :</strong> Deux caractères sans espace :
 * <ul>
 *   <li>Premier caractère : niveau (a, b ou c en minuscule)</li>
 *   <li>Deuxième caractère : position (1 à 9)</li>
 *   <li>Exemple : "a5" = niveau A, case centrale</li>
 * </ul>
 * </p>
 *
 * @author Votre Nom
 * @version 1.0
 * @see MoteurDeJeu
 * @see Plateau3D
 * @see EtatTicTacToe3D
 * @see Position3D
 */
public class MoteurTicTacToe3D extends MoteurDeJeu {

    /**
     * Identifiant de version pour la sérialisation.
     * <p>
     * Permet de gérer la compatibilité lors de la sérialisation/désérialisation
     * de l'objet (utile pour la sauvegarde de parties ou le mode réseau).
     * </p>
     */
    private static final long serialVersionUID = 1L;

    /**
     * Construit un nouveau moteur de jeu Tic-Tac-Toe 3D.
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
    public MoteurTicTacToe3D(Joueur joueur1, Joueur joueur2,
                             Affichage affichage, LectureEntree lectureEntree) {
        super(joueur1, joueur2, affichage, lectureEntree);
    }

    /**
     * Initialise l'état du jeu Tic-Tac-Toe 3D.
     * <p>
     * Crée un nouveau plateau 3D composé de 3 grilles superposées (niveaux a, b, c),
     * chacune contenant 9 cases (3×3). Le plateau est initialisé avec toutes les
     * cases vides et est ensuite encapsulé dans un objet {@link EtatTicTacToe3D}
     * qui gère l'état complet de la partie.
     * </p>
     * <p>
     * Cette méthode est appelée automatiquement lors du démarrage d'une nouvelle partie
     * par la classe parente {@link MoteurDeJeu}.
     * </p>
     *
     * @see Plateau3D
     * @see EtatTicTacToe3D
     */
    @Override
    protected void initialiserEtatJeu() {
        Plateau3D plateau = new Plateau3D();
        plateau.initialiser();
        etatJeu = new EtatTicTacToe3D(plateau, joueurs);
    }

    /**
     * Vérifie si l'action saisie par le joueur est valide.
     * <p>
     * Une action est valide si elle respecte le format exact requis :
     * <ul>
     *   <li>Longueur exacte de 2 caractères</li>
     *   <li>Premier caractère : niveau 'a', 'b' ou 'c' (minuscule uniquement)</li>
     *   <li>Deuxième caractère : chiffre entre '1' et '9'</li>
     * </ul>
     * </p>
     * <p>
     * <strong>Exemples valides :</strong> "a1", "b5", "c9"<br>
     * <strong>Exemples invalides :</strong> "A1" (majuscule), "a10" (trop long),
     * "d5" (niveau inexistant), "a0" (case inexistante)
     * </p>
     * <p>
     * <strong>Note :</strong> Cette méthode ne vérifie pas si la case est déjà occupée,
     * seulement si le format de l'entrée est correct. La vérification de l'occupation
     * est gérée par le plateau lui-même lors de la tentative de placement.
     * </p>
     *
     * @param action La chaîne de caractères saisie par le joueur au format "niveau + case"
     *               (ex: "a5", "b3", "c9")
     * @return {@code true} si le format de l'action est valide,
     *         {@code false} sinon (null, mauvaise longueur, caractères invalides)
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
     * <p>
     * Décompose la chaîne d'action en deux parties :
     * <ul>
     *   <li>Le caractère de niveau ('a', 'b' ou 'c')</li>
     *   <li>Le numéro de case (1 à 9)</li>
     * </ul>
     * puis crée un objet {@link Position3D} représentant cette position dans
     * l'espace tridimensionnel du jeu.
     * </p>
     * <p>
     * <strong>Exemples de conversion :</strong>
     * <ul>
     *   <li>"a5" → Position3D(niveau='a', case=5) = centre du niveau bas</li>
     *   <li>"b1" → Position3D(niveau='b', case=1) = coin supérieur gauche du niveau milieu</li>
     *   <li>"c9" → Position3D(niveau='c', case=9) = coin inférieur droit du niveau haut</li>
     * </ul>
     * </p>
     * <p>
     * <strong>Précondition :</strong> Cette méthode suppose que l'action a déjà été
     * validée par {@link #estActionValide(String)} et représente donc un format
     * valide (2 caractères : niveau + case).
     * </p>
     *
     * @param action La chaîne représentant la position 3D choisie (format "niveau + case")
     * @return La position {@link Position3D} correspondante dans le cube de jeu
     * @throws NumberFormatException si le second caractère ne peut pas être converti en nombre
     *         (ne devrait pas se produire si estActionValide() a été appelé avant)
     * @see Position3D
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