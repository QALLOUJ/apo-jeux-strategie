package puissancequatre;

import moteur.*;

/**
 * Moteur de jeu spécifique pour le jeu Puissance 4.
 * <p>
 * Le Puissance 4 est un jeu de stratégie où deux joueurs s'affrontent sur une
 * grille verticale de 6 lignes et 7 colonnes. Les jetons tombent par gravité
 * jusqu'à la position la plus basse disponible dans la colonne choisie.
 * Le but est d'aligner 4 jetons de sa couleur horizontalement, verticalement
 * ou en diagonale.
 * </p>
 * <p>
 * Cette classe étend {@link MoteurDeJeu} et implémente les règles spécifiques
 * du Puissance 4, notamment :
 * <ul>
 *   <li>La gestion de la gravité (les jetons tombent)</li>
 *   <li>La validation des colonnes (une colonne peut être pleine)</li>
 *   <li>L'analyse des actions (conversion colonne → position finale)</li>
 * </ul>
 * </p>
 *
 * @author Votre Nom
 * @version 1.0
 * @see MoteurDeJeu
 * @see PlateauPuissanceQuatre
 * @see EtatPuissanceQuatre
 */
public class MoteurPuissanceQuatre extends MoteurDeJeu {

    /**
     * Nombre de colonnes du plateau de Puissance 4.
     * <p>
     * Un plateau standard de Puissance 4 possède 7 colonnes numérotées de 1 à 7.
     * </p>
     */
    private static final int COLONNES = 7;

    /**
     * Construit un nouveau moteur de jeu Puissance 4.
     * <p>
     * Initialise le moteur avec deux joueurs, une interface d'affichage
     * et une interface de lecture des entrées utilisateur.
     * </p>
     *
     * @param joueur1 Le premier joueur (joue en premier), ne doit pas être null
     * @param joueur2 Le deuxième joueur, ne doit pas être null
     * @param affichage L'interface d'affichage pour communiquer avec l'utilisateur, ne doit pas être null
     * @param lectureEntree L'interface de lecture des actions des joueurs, ne doit pas être null
     * @throws NullPointerException si un des paramètres est null
     */
    public MoteurPuissanceQuatre(Joueur joueur1, Joueur joueur2,
                                 Affichage affichage, LectureEntree lectureEntree) {
        super(joueur1, joueur2, affichage, lectureEntree);
    }

    /**
     * Initialise l'état du jeu Puissance 4.
     * <p>
     * Crée un nouveau plateau de Puissance 4 (6 lignes × 7 colonnes) et
     * l'encapsule dans un objet {@link EtatPuissanceQuatre} qui gère
     * l'état complet de la partie.
     * </p>
     * <p>
     * Cette méthode est appelée automatiquement lors du démarrage d'une nouvelle partie.
     * </p>
     *
     * @see PlateauPuissanceQuatre
     * @see EtatPuissanceQuatre
     */
    @Override
    protected void initialiserEtatJeu() {
        PlateauPuissanceQuatre plateau = new PlateauPuissanceQuatre();
        this.etatJeu = new EtatPuissanceQuatre(plateau, joueurs);
    }

    /**
     * Vérifie si l'action saisie par le joueur est valide.
     * <p>
     * Une action est valide si :
     * <ul>
     *   <li>Elle peut être convertie en un nombre entier</li>
     *   <li>Le numéro de colonne est compris entre 1 et 7 inclus</li>
     *   <li>La colonne choisie n'est pas pleine</li>
     * </ul>
     * </p>
     * <p>
     * <strong>Format attendu :</strong> Un numéro de colonne entre 1 et 7.
     * Par exemple : "3" pour jouer dans la colonne 3.
     * </p>
     *
     * @param action La chaîne de caractères saisie par le joueur représentant
     *               le numéro de la colonne où il souhaite jouer
     * @return {@code true} si l'action est valide (colonne valide et non pleine),
     *         {@code false} sinon (format incorrect, colonne invalide ou pleine)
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
     * <p>
     * Dans le Puissance 4, le joueur choisit uniquement la colonne. Cette méthode
     * calcule automatiquement la ligne où le jeton va tomber en fonction de la gravité.
     * Le jeton tombe jusqu'à la position la plus basse disponible dans la colonne.
     * </p>
     * <p>
     * <strong>Exemple :</strong> Si le joueur choisit la colonne 3 et que les lignes
     * 6, 5 et 4 sont déjà occupées, le jeton sera placé en ligne 3.
     * </p>
     * <p>
     * <strong>Précondition :</strong> Cette méthode suppose que l'action a déjà été
     * validée par {@link #estActionValide(String)}.
     * </p>
     *
     * @param action La chaîne représentant le numéro de colonne choisi (entre 1 et 7)
     * @return La position finale {@link PositionPuissanceQuatre} où le jeton sera placé,
     *         calculée en tenant compte de la gravité
     * @throws NumberFormatException si l'action ne peut pas être convertie en nombre
     *         (ne devrait pas se produire si estActionValide() a été appelé avant)
     * @see PositionPuissanceQuatre
     * @see PlateauPuissanceQuatre#obtenirPositionSommet(int)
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