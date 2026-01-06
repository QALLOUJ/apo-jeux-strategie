package moteur;

/*
 * Interface pour la lecture des actions d’un joueur
 * (clavier, réseau, IA, etc.)
 */
public interface LectureEntree {

    /*
     * Lit l’action choisie par un joueur
     *
     * @param joueur le joueur qui doit jouer
     * @return l’action saisie sous forme de String
     */
    String lireAction(Joueur joueur);
}
