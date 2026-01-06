package moteur;

import java.util.List;

/**
 * Interface définissant le contrat pour l'affichage du jeu.
 * <p>
 * Cette interface permet de séparer la logique métier (moteur de jeu) de la logique
 * de présentation (affichage). Différentes implémentations peuvent être créées
 * (terminal, graphique, web, etc.) sans modifier le code du moteur.
 * </p>
 * <p>
 * Elle suit le patron de conception Strategy en permettant d'interchanger
 * différents modes d'affichage de manière transparente.
 * </p>
 *
 * @author Votre Nom
 * @version 1.0
 * @see AffichageTerminal
 * @see MoteurDeJeu
 */
public interface Affichage {

    /**
     * Affiche l'état actuel du plateau de jeu.
     * <p>
     * Cette méthode doit représenter visuellement toutes les cases du plateau,
     * les symboles des joueurs ('X', 'O') et les cases vides. Le format
     * d'affichage doit s'adapter au type de plateau (2D ou 3D).
     * </p>
     *
     * @param plateau Le plateau de jeu à afficher, ne doit pas être null
     * @throws NullPointerException si plateau est null
     */
    void afficherPlateau(Plateau plateau);

    /**
     * Affiche un message générique à l'utilisateur.
     * <p>
     * Utilisé pour communiquer diverses informations : messages d'erreur,
     * notifications système, instructions, messages de bienvenue, etc.
     * </p>
     *
     * @param message Le texte du message à afficher, ne doit pas être null
     * @throws NullPointerException si message est null
     */
    void afficherMessage(String message);

    /**
     * Affiche l'annonce de victoire avec mise en évidence de la combinaison gagnante.
     * <p>
     * Cette méthode doit féliciter le gagnant, afficher le plateau final et
     * mettre en évidence visuellement les positions formant l'alignement gagnant
     * (par exemple avec une couleur différente, des symboles spéciaux, etc.).
     * </p>
     *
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
     * <p>
     * Appelée lorsque toutes les cases du plateau sont remplies et qu'aucun
     * joueur n'a réalisé d'alignement gagnant. La partie se termine sans vainqueur.
     * </p>
     */
    void afficherPartieNulle();

    /**
     * Indique quel joueur doit jouer le prochain coup.
     * <p>
     * Affiche le nom du joueur et son symbole pour indiquer clairement
     * à qui est le tour de jouer. Par exemple : "Tour de Alice (X)" ou "Tour de l'IA (O)".
     * </p>
     *
     * @param joueur Le joueur dont c'est le tour, ne doit pas être null
     * @throws NullPointerException si joueur est null
     */
    void afficherTourJoueur(Joueur joueur);

    /**
     * Affiche un aperçu temporaire du plateau avec un coup potentiel avant validation.
     * <p>
     * Cette méthode permet de prévisualiser l'effet d'un coup sans modifier
     * réellement le plateau. Utile pour :
     * <ul>
     *   <li>Montrer où l'IA envisage de jouer</li>
     *   <li>Permettre au joueur de confirmer son choix avant validation</li>
     *   <li>Améliorer l'expérience utilisateur en donnant un retour visuel</li>
     * </ul>
     * <strong>Important :</strong> Cette méthode ne doit pas modifier l'état réel du plateau.
     * </p>
     *
     * @param plateau L'état actuel du plateau (non modifié), ne doit pas être null
     * @param position La position où le coup serait joué, ne doit pas être null
     * @param symbole Le symbole du joueur ('X' ou 'O')
     * @throws NullPointerException si plateau ou position est null
     */
    void afficherApercuCoup(Plateau plateau, Position position, char symbole);

    /**
     * Affiche le menu principal du jeu avec les options disponibles.
     * <p>
     * Le menu doit présenter les choix suivants :
     * <ul>
     *   <li>Choix du type de jeu (TicTacToe, Puissance 4, TicTacToe 3D)</li>
     *   <li>Choix du mode de jeu (Local, IA, Distant)</li>
     *   <li>Options de configuration</li>
     *   <li>Option pour quitter le jeu</li>
     * </ul>
     * </p>
     */
    void afficherMenuPrincipal();

    /**
     * Affiche un message d'erreur lorsque l'utilisateur fait un choix invalide.
     * <p>
     * Cette méthode est appelée dans les situations suivantes :
     * <ul>
     *   <li>Case déjà occupée</li>
     *   <li>Position hors des limites du plateau</li>
     *   <li>Format d'entrée incorrect</li>
     *   <li>Choix de menu non valide</li>
     * </ul>
     * Le message d'erreur doit être clair et indiquer à l'utilisateur
     * comment corriger son action.
     * </p>
     */
    void afficherErreurChoixInvalide();
}