package puissancequatre;

import moteur.EtatJeu;
import moteur.Joueur;
import moteur.Plateau;
import moteur.Position;
import java.util.List;
import java.util.ArrayList;


public class EtatPuissanceQuatre extends EtatJeu {

    private List<Joueur> joueurs;
    private Joueur joueurGagnant;
    private boolean partieTerminee;
    private List<Position> positionsGagnantes; // ← AJOUTÉ


    public EtatPuissanceQuatre(Plateau plateau, List<Joueur> joueurs) {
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
        PlateauPuissanceQuatre plateauP4 = (PlateauPuissanceQuatre) plateau;
        List<Position> alignement = plateauP4.verifierVictoire(symboleJoueur);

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


    public List<Position> obtenirPositionsGagnantes() { // ← AJOUTÉ
        return positionsGagnantes;
    }


    private Joueur trouverJoueur(char symbole) {
        for (Joueur joueur : joueurs) {
            if (joueur.getSymbole() == symbole) {
                return joueur;
            }
        }
        return null;
    }
}