package puissancequatre;

import moteur.EtatJeu;
import moteur.Joueur;
import moteur.Plateau;
import moteur.Position;
import java.util.List;
import java.util.ArrayList;

/**
 * Classe EtatPuissanceQuatre - Gère l'état et les conditions de fin du Puissance 4.
 * Détecte les victoires (4 alignés) et les matchs nuls.
 */
public class EtatPuissanceQuatre extends EtatJeu {

    private List<Joueur> joueurs;
    private Joueur joueurGagnant;
    private boolean partieTerminee;
    private List<Position> positionsGagnantes;

    /**
     * Constructeur - Initialise l'état avec le plateau et les joueurs.
     * @param plateau Le plateau de Puissance 4
     * @param joueurs La liste des joueurs
     */
    public EtatPuissanceQuatre(Plateau plateau, List<Joueur> joueurs) {
        super(plateau);
        this.joueurs = joueurs;
        this.joueurGagnant = null;
        this.partieTerminee = false;
        this.positionsGagnantes = new ArrayList<>();
    }

    /**
     * Met à jour l'état après un coup en vérifiant victoire ou égalité.
     * @param position La colonne du coup joué
     * @param symboleJoueur Le symbole du joueur
     */
    @Override
    public void mettreAJourEtat(Position position, char symboleJoueur) {
        // Placer le pion sur le plateau
        plateau.placerPion(position, symboleJoueur);

        // Vérifier si ce coup fait gagner le joueur
        PlateauPuissanceQuatre plateauP4 = (PlateauPuissanceQuatre) plateau;
        List<Position> alignement = plateauP4.verifierVictoire(symboleJoueur);

        if (!alignement.isEmpty()) {
            // Victoire détectée : 4 symboles alignés
            positionsGagnantes = alignement;
            joueurGagnant = trouverJoueur(symboleJoueur);
            partieTerminee = true;
        }
        // Sinon, vérifier si le plateau est plein (nul)
        else if (plateau.estPlein()) {
            // Match nul : aucun alignement et plateau plein
            partieTerminee = true;
        }
    }

    /**
     * Vérifie si la partie est terminée.
     * @return true si victoire ou égalité, false sinon
     */
    @Override
    public boolean estPartieTerminee() {
        return partieTerminee;
    }

    /**
     * Retourne le gagnant de la partie.
     * @return Le joueur gagnant, ou null s'il n'y a pas de gagnant
     */
    @Override
    public Joueur obtenirGagnant() {
        return joueurGagnant;
    }

    /**
     * Vérifie si la partie est nulle.
     * @return true si match nul (plateau plein et pas de victoire), false sinon
     */
    @Override
    public boolean estPartieNulle() {
        return partieTerminee && joueurGagnant == null && plateau.estPlein();
    }

    /**
     * Retourne les positions formant l'alignement gagnant.
     * @return Liste des positions gagnantes, vide s'il n'y a pas de victoire
     */
    @Override
    public List<Position> obtenirPositionsGagnantes() {
        return positionsGagnantes;
    }

    /**
     * Trouve le joueur ayant le symbole spécifié.
     * @param symbole Le symbole du joueur
     * @return Le joueur correspondant, ou null s'il n'existe pas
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