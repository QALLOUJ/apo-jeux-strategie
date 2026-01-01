package tictactoe3d;

import moteur.*;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * Gère l'état du tic-tac-toe 3D
 */
public class EtatTicTacToe3D extends EtatJeu implements Serializable {
    private static final long serialVersionUID = 1L;

    private Plateau3D plateau;
    private Joueur gagnant;
    private boolean partieTerminee;
    private List<Position> positionsGagnantes;
    private List<Joueur> joueurs; // Ajouter la liste des joueurs

    public EtatTicTacToe3D(Plateau3D plateau, List<Joueur> joueurs) {
        super(plateau);
        this.plateau = plateau;
        this.joueurs = joueurs;
        this.gagnant = null;
        this.partieTerminee = false;
        this.positionsGagnantes = new ArrayList<>();
    }

    @Override
    public void mettreAJourEtat(Position pos, char symbole) {
        Position3D pos3d = (Position3D) pos;
        plateau.placerSymbole(pos3d, symbole);

        // Vérifier si la partie est terminée
        List<Position> alignement = plateau.verifierVictoire(symbole);
        if (!alignement.isEmpty()) {
            // Victoire trouvée
            partieTerminee = true;
            positionsGagnantes = alignement;
            gagnant = trouverJoueur(symbole); // 🔥 DÉFINIR LE GAGNANT ICI
        } else if (verifierNul()) {
            // Partie nulle
            partieTerminee = true;
        }
    }

    /**
     * Trouve le joueur correspondant à un symbole donné.
     */
    private Joueur trouverJoueur(char symbole) {
        for (Joueur joueur : joueurs) {
            if (joueur.getSymbole() == symbole) {
                return joueur;
            }
        }
        return null;
    }

    /**
     * Vérifie si la partie est nulle (plateau plein)
     */
    private boolean verifierNul() {
        char[][][] grille = plateau.getGrille();
        for (int n = 0; n < 3; n++) {
            for (int l = 0; l < 3; l++) {
                for (int c = 0; c < 3; c++) {
                    if (grille[n][l][c] == ' ') return false;
                }
            }
        }
        return true;
    }

    @Override
    public boolean estPartieTerminee() {
        return partieTerminee;
    }

    @Override
    public boolean estPartieNulle() {
        return partieTerminee && gagnant == null;
    }

    @Override
    public Joueur obtenirGagnant() {
        return gagnant;
    }

    public void definirGagnant(Joueur joueur) {
        this.gagnant = joueur;
    }

    @Override
    public Plateau obtenirPlateau() {
        return plateau;
    }

    @Override
    public List<Position> obtenirPositionsGagnantes() {
        return positionsGagnantes;
    }

    public void initialiser() {
        plateau.initialiser();
        gagnant = null;
        partieTerminee = false;
        positionsGagnantes.clear();
    }
}