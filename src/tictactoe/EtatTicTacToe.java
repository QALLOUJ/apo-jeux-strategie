package tictactoe;

import moteur.EtatJeu;
import moteur.Joueur;
import moteur.Plateau;
import moteur.Position;
import java.util.List;
import java.util.ArrayList;

/**
 * Implémentation concrète de EtatJeu pour le jeu du Tic-Tac-Toe.
 *
 * Gère l'état complet d'une partie de Tic-Tac-Toe :
 * - La mise à jour du plateau après chaque coup
 * - La détection des victoires (alignement de 3 pions)
 * - La détection des matchs nuls
 * - L'identification du joueur gagnant
 */
public class EtatTicTacToe extends EtatJeu {

    private List<Joueur> joueurs;
    private Joueur joueurGagnant;
    private boolean partieTerminee;
    private List<Position> positionsGagnantes; // ← AJOUTÉ

    /**
     * Constructeur de l'état du Tic-Tac-Toe.
     *
     * @param plateau Le plateau du Tic-Tac-Toe
     * @param joueurs La liste des deux joueurs
     */
    public EtatTicTacToe(Plateau plateau, List<Joueur> joueurs) {
        super(plateau);
        this.joueurs = joueurs;
        this.joueurGagnant = null;
        this.partieTerminee = false;
        this.positionsGagnantes = new ArrayList<>(); // ← AJOUTÉ
    }

    @Override
    public void mettreAJourEtat(Position position, char symboleJoueur) {
        // Placer le pion sur le plateau
        plateau.placerPion(position, symboleJoueur);

        // Vérifier si ce coup fait gagner le joueur
        PlateauTicTacToe plateauTTT = (PlateauTicTacToe) plateau;
        List<Position> alignement = plateauTTT.verifierVictoire(symboleJoueur);

        if (!alignement.isEmpty()) {
            // Victoire détectée
            positionsGagnantes = alignement; // ← AJOUTÉ
            joueurGagnant = trouverJoueur(symboleJoueur);
            partieTerminee = true;
        }
        // Sinon, vérifier si le plateau est plein (nul)
        else if (plateau.estPlein()) {
            // Match nul
            partieTerminee = true;
        }
    }

    @Override
    public boolean estPartieTerminee() {
        return partieTerminee;
    }

    @Override
    public Joueur obtenirGagnant() {
        return joueurGagnant;
    }

    @Override
    public boolean estPartieNulle() {
        return partieTerminee && joueurGagnant == null && plateau.estPlein();
    }

    /**
     * Retourne les positions formant l'alignement gagnant.
     *
     * @return Liste des positions gagnantes (vide si pas de victoire)
     */
    public List<Position> obtenirPositionsGagnantes() { // ← AJOUTÉ
        return positionsGagnantes;
    }

    /**
     * Trouve le joueur correspondant à un symbole donné.
     *
     * @param symbole Le symbole du joueur ('X' ou 'O')
     * @return Le joueur correspondant, ou null si non trouvé
     */
    private Joueur trouverJoueur(char symbole) {
        for (Joueur joueur : joueurs) {
            if (joueur.getSymbole() == symbole) {
                return joueur;
            }
        }
        return null;
    }
}