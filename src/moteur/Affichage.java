package moteur;

import java.util.List;



/**
 * Interface définissant les méthodes d'affichage pour un jeu.
 * Cette interface permet de séparer la logique d'affichage de la logique du jeu,
 * facilitant ainsi l'ajout de différents modes d'affichage (terminal, graphique, réseau, etc.).
 *
 * Les implémentations de cette interface doivent gérer :
 * - L'affichage du plateau de jeu
 * - L'affichage des messages informatifs
 * - L'affichage des résultats de partie
 * - L'affichage du tour des joueurs
 *
 */
public interface Affichage {

    /**
     * Affiche le plateau de jeu dans son état actuel.
     * Le plateau doit être affiché de manière lisible et claire pour les joueurs.
     *
     * @param plateau Le plateau à afficher
     */
    void afficherPlateau(Plateau plateau);

    /**
     * Affiche un message générique à l'utilisateur.
     * Cette méthode est utilisée pour afficher des informations,
     * des instructions, ou des messages d'erreur.
     *
     * @param message Le message à afficher
     */
    void afficherMessage(String message);

    /**
     * Affiche le message de victoire avec le plateau final.
     * Cette méthode doit mettre en évidence le joueur gagnant
     * et afficher le plateau avec la configuration gagnante.
     *
     * @param joueur Le joueur gagnant
     * @param plateau Le plateau final avec la configuration gagnante
     */
    void afficherGagnant(Joueur joueur, Plateau plateau, List<Position> positionsGagnantes);

    /**
     * Affiche le message indiquant que la partie est nulle.
     * Cette méthode est appelée lorsque le plateau est plein
     * sans qu'aucun joueur n'ait gagné.
     */
    void afficherPartieNulle();

    /**
     * Affiche un message indiquant le tour du joueur spécifié.
     * Cette méthode est appelée au début de chaque tour pour
     * indiquer au joueur que c'est à lui de jouer.
     *
     * @param joueur Le joueur dont c'est le tour
     */
    void afficherTourJoueur(Joueur joueur);
    void afficherApercuCoup(Plateau plateau, Position position, char symbole);
    void afficherMenuPrincipal();
    void afficherErreurChoixInvalide();
    void afficherMessageFin();
}
