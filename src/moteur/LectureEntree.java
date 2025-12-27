package moteur;

/**
 * Interface pour lire les actions saisies par les joueurs.
 *
 * Cette interface abstrait la manière dont les entrées sont lues.
 * Différentes implémentations peuvent être créées : terminal, réseau, interface graphique
 */
public interface LectureEntree {

    /**
     * Lit l'action d'un joueur.
     *
     * Demande au joueur spécifié de saisir son action.
     * Cette méthode peut bloquer en attendant une réponse de l'utilisateur.
     *
     * @param joueur Le joueur dont on attend l'action
     * @return La chaîne de caractères représentant l'action (ex: "5" pour tic-tac-toe, "3" pour puissance-quatre)
     */
    String lireAction(Joueur joueur);

    /**
     * Valide si une action saisie est valide pour le plateau actuel.
     *
     * Cette méthode vérifie que l'action peut être interprétée et correspond
     * à un coup valide sur le plateau.
     *
     * @param action La chaîne de caractères représentant l'action
     * @param plateau Le plateau actuel du jeu
     * @return true si l'action est valide, false sinon
     */
    boolean estValide(String action, Plateau plateau);
}