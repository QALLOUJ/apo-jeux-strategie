package moteur;

import java.util.List;
import java.util.ArrayList;
import terminal.AffichageTerminal;
import terminal.LectureEntreeTerminal;

/**
 * Classe abstraite représentant le moteur générique d'un jeu au tour par tour.
 * Gère le déroulement complet d'une partie :
 * - Alternance des tours entre les joueurs
 * - Lecture et validation des actions
 * - Affichage de l'état du jeu
 * - Détection de la fin de partie
 *
 * Les jeux spécifiques (Tic-Tac-Toe, Puissance-Quatre, etc.) héritent de cette classe
 * et implémentent les méthodes abstraites selon leurs règles propres.
 */
public abstract class MoteurDeJeu {

    protected Joueur joueurCourant;
    protected List<Joueur> joueurs;
    protected int indexJoueurCourant;
    protected EtatJeu etatJeu;
    protected Affichage affichage;
    protected LectureEntree lectureEntree;
    protected int[] scores; // scores cumulés pour plusieurs parties

    public MoteurDeJeu(Joueur joueur1, Joueur joueur2,
                       Affichage affichage, LectureEntree lectureEntree) {

        this.joueurs = new ArrayList<>();
        this.joueurs.add(joueur1);
        this.joueurs.add(joueur2);

        this.indexJoueurCourant = 0;
        this.joueurCourant = joueurs.get(indexJoueurCourant);

        this.affichage = affichage;
        this.lectureEntree = lectureEntree;

        this.scores = new int[2]; // initialisés à 0
    }

    public void demarrerJeu() {
        affichage.afficherMessage("Joueur 1 : " + joueurs.get(0).toString());
        affichage.afficherMessage("Joueur 2 : " + joueurs.get(1).toString());
        affichage.afficherMessage("");

        int nbParties = ((AffichageTerminal) affichage).demanderNbParties();

        // Variable pour l'alternance
        int indexJoueurQuiCommence = 0; // 0 = joueur 1, 1 = joueur 2

        for (int partie = 1; partie <= nbParties; partie++) {
            affichage.afficherMessage("=== Partie " + partie + " ===");
            initialiserEtatJeu();

            // === ALTERNANCE : Qui commence cette partie ? ===
            indexJoueurCourant = indexJoueurQuiCommence;
            joueurCourant = joueurs.get(indexJoueurCourant);

            // Afficher qui commence
            affichage.afficherMessage(joueurCourant.getNom() +
                    " (" + joueurCourant.getSymbole() + ") commence !");
            affichage.afficherMessage("");

            while (!etatJeu.estPartieTerminee()) {
                affichage.afficherPlateau(etatJeu.obtenirPlateau());
                jouerTour();
            }

            afficherResultatFinal();

            // Mettre à jour le score si gagnant
            Joueur gagnant = etatJeu.obtenirGagnant();
            if (gagnant != null) {
                int idx = joueurs.indexOf(gagnant);
                scores[idx]++;
            }

            affichage.afficherMessage("Score actuel : " + joueurs.get(0).getNom() + " = " + scores[0]
                    + " | " + joueurs.get(1).getNom() + " = " + scores[1]);
            affichage.afficherMessage("");

            // === PRÉPARER LA PROCHAINE PARTIE : Alternance ===
            indexJoueurQuiCommence = (indexJoueurQuiCommence + 1) % 2; // 0→1, 1→0
        }

        affichage.afficherMessage("=== Session terminée ===");
        ((AffichageTerminal) affichage).afficherVainqueurSession(
                joueurs.get(0), scores[0],
                joueurs.get(1), scores[1]
        );

    }

    /**
     * Gestion d’un tour de jeu avec :
     * - lecture du coup
     * - vérification
     * - prévisualisation
     * - confirmation
     */
    protected void jouerTour() {
        affichage.afficherTourJoueur(joueurCourant);
        boolean coupConfirme = false;

        while (!coupConfirme) {
            try {
                // Lire l'action
                String actionStr;

if (joueurCourant instanceof JoueurIA) {
    // 🤖 IA joue toute seule
    actionStr = joueurCourant.jouer(etatJeu.obtenirPlateau());
    affichage.afficherMessage("IA joue : " + actionStr);
} else {
    // 👤 Joueur humain
    actionStr = lectureEntree.lireAction(joueurCourant);
}


                // Vérifier syntaxiquement
                if (!estActionValide(actionStr)) {
                    affichage.afficherMessage("❌ Action invalide ! Veuillez réessayer.");
                    affichage.afficherMessage("");
                    continue;
                }

                // Convertir en position
                Position position = analyserAction(actionStr);

                // Vérifier plateau valide & case libre
                if (!etatJeu.obtenirPlateau().estPositionValide(position)
                        || !etatJeu.obtenirPlateau().estVide(position)) {
                    affichage.afficherMessage("❌ Coup impossible sur cette case !");
                    affichage.afficherMessage("");
                    continue;
                }


                affichage.afficherApercuCoup(etatJeu.obtenirPlateau(), position, joueurCourant.getSymbole());

                affichage.afficherMessage("Confirmer le coup ? (Entrée = OUI / autre = NON)");
                String confirmation;

if (joueurCourant instanceof JoueurIA) {
    confirmation = ""; // l'IA confirme automatiquement
} else {
    confirmation = lectureEntree.lireAction(joueurCourant);
}


                if (confirmation.isEmpty()) {
                    etatJeu.mettreAJourEtat(position, joueurCourant.getSymbole());
                    affichage.afficherMessage("✓ Coup joué avec succès !");
                    affichage.afficherMessage("");
                    coupConfirme = true;
                } else {
                    affichage.afficherMessage("↩️ Coup annulé. Rejouez !");
                    affichage.afficherMessage("");
                }

            } catch (Exception e) {
                affichage.afficherMessage("❌ Erreur : " + e.getMessage());
                affichage.afficherMessage("");
            }
        }

        if (!etatJeu.estPartieTerminee()) {
            changerJoueur();
        }
    }

    protected void changerJoueur() {
        indexJoueurCourant = (indexJoueurCourant + 1) % joueurs.size();
        joueurCourant = joueurs.get(indexJoueurCourant);
    }

    protected void afficherResultatFinal() {
        Joueur gagnant = etatJeu.obtenirGagnant();

        if (gagnant != null) {
            List<Position> positionsGagnantes = etatJeu.obtenirPositionsGagnantes();
            affichage.afficherGagnant(gagnant, etatJeu.obtenirPlateau(), positionsGagnantes);
        } else if (etatJeu.estPartieNulle()) {
            affichage.afficherPlateau(etatJeu.obtenirPlateau());
            affichage.afficherPartieNulle();
        }
    }

    // ========= MÉTHODES ABSTRAITES =========
    protected abstract void initialiserEtatJeu();
    protected abstract boolean estActionValide(String action);
    protected abstract Position analyserAction(String action);

    // ========= GETTERS =========
    public Joueur obtenirJoueurCourant() { return joueurCourant; }
    public EtatJeu obtenirEtatJeu() { return etatJeu; }
    public List<Joueur> obtenirJoueurs() { return joueurs; }
}
