package moteur;

import java.util.List;

/**
 * Interface définissant le contrat pour l'affichage du jeu.
 */
public interface Affichage {

    /**
     * Affiche l'état actuel du plateau de jeu.
     * Cette méthode doit représenter visuellement toutes les cases du plateau,
     * les symboles des joueurs ('X', 'O') et les cases vides. Le format
     * d'affichage doit s'adapter au type de plateau (2D ou 3D).
     * @param plateau Le plateau de jeu à afficher, ne doit pas être null
     * @throws NullPointerException si plateau est null
     */
    void afficherPlateau(Plateau plateau);

    /**
     * Affiche un message générique à l'utilisateur.
     * @param message Le texte du message à afficher, ne doit pas être null
     * @throws NullPointerException si message est null
     */
    void afficherMessage(String message);

    /**
     * Affiche l'annonce de victoire avec mise en évidence de la combinaison gagnante.
     * @param joueur Le joueur qui a gagné la partie, ne doit pas être null
     * @param plateau L'état final du plateau de jeu, ne doit pas être null
     * @param positionsGagnantes Liste des positions formant la combinaison gagnante
     *                          (ligne, colonne ou diagonale), ne doit pas être null ou vide
     * @throws NullPointerException si un des paramètres est null
     * @throws IllegalArgumentException si positionsGagnantes est vide
     */
    void afficherGagnant(Joueur joueur, Plateau plateau, List<Position> positionsGagnantes);

    /**
     * Affiche l'annonce d'une partie nulle (match nul).
     * Appelée lorsque toutes les cases du plateau sont remplies et qu'aucun
     * joueur n'a réalisé d'alignement gagnant. La partie se termine sans vainqueur.
     */
    void afficherPartieNulle();

    /**
     * Indique quel joueur doit jouer le prochain coup.
     * Affiche le nom du joueur et son symbole pour indiquer clairement
     * à qui est le tour de jouer. Par exemple : "Tour de Alice (X)" ou "Tour de l'IA (O)".
     * @param joueur Le joueur dont c'est le tour, ne doit pas être null
     * @throws NullPointerException si joueur est null
     */
    void afficherTourJoueur(Joueur joueur);

    /**
     * Affiche un aperçu temporaire du plateau avec un coup potentiel avant validation.
     */
    void afficherApercuCoup(Plateau plateau, Position position, char symbole);

    /**
     * Affiche le menu principal du jeu avec les options disponibles.
     */
    void afficherMenuPrincipal();

    void afficherErreurChoixInvalide();
}