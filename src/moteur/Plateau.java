package moteur;

/**
 * Interface représentant un plateau de jeu générique.
 *
 * Cette interface définit les opérations communes à tous les plateaux.
 * Chaque jeu (TicTacToe, Puissance4, etc.) fournira sa propre implémentation.
 */
public interface Plateau {

    /**
     * Vérifie si une position est valide sur le plateau.
     *
     * @param position Position à vérifier
     * @return true si la position est dans les limites du plateau
     */
    boolean estPositionValide(Position position);

    /**
     * Vérifie si une case du plateau est vide.
     *
     * @param position Position à vérifier
     * @return true si la case est vide, false sinon
     */
    boolean estVide(Position position);

    /**
     * Place un pion du joueur à une position donnée.
     *
     * @param position Position où placer le pion
     * @param symboleJoueur Symbole du joueur (ex : 'X' ou 'O')
     */
    void placerPion(Position position, char symboleJoueur);

    /**
     * Vérifie si le plateau est complètement rempli.
     *
     * @return true si aucune case n'est vide, false sinon
     */
    boolean estPlein();

    /**
     * Retourne le symbole présent dans une case donnée.
     *
     * @param position Position ciblée
     * @return caractère représentant la case (symbole joueur ou vide)
     */
    char getCase(Position position);

    /**
     * Retourne une représentation textuelle du plateau.
     *
     * @return état actuel du plateau sous forme de chaîne de caractères
     */
    String obtenirRepresentation();
    String obtenirApercu(Position position, char symbole);

}
