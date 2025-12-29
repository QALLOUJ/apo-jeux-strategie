package moteur;
import java.util.List;
import java.util.ArrayList;


/**
 * Classe abstraite représentant le moteur générique d'un jeu au tour par tour.
 * Cette classe gère le déroulement complet d'une partie :
 * - L'alternance des tours entre les joueurs
 * - La lecture et validation des actions
 * - L'affichage de l'état du jeu
 * - La détection de la fin de partie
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

    public MoteurDeJeu(Joueur joueur1, Joueur joueur2,
                       Affichage affichage, LectureEntree lectureEntree) {

        this.joueurs = new ArrayList<>();
        this.joueurs.add(joueur1);
        this.joueurs.add(joueur2);

        this.indexJoueurCourant = 0;
        this.joueurCourant = joueurs.get(indexJoueurCourant);

        this.affichage = affichage;
        this.lectureEntree = lectureEntree;
    }

    public void demarrerJeu() {
        affichage.afficherMessage("╔════════════════════════════════════════╗");
        affichage.afficherMessage("║       DÉBUT DE LA PARTIE !             ║");
        affichage.afficherMessage("╚════════════════════════════════════════╝");
        affichage.afficherMessage("");
        affichage.afficherMessage("Joueur 1 : " + joueurs.get(0).toString());
        affichage.afficherMessage("Joueur 2 : " + joueurs.get(1).toString());
        affichage.afficherMessage("");

        initialiserEtatJeu();

        while (!etatJeu.estPartieTerminee()) {
            affichage.afficherPlateau(etatJeu.obtenirPlateau());
            jouerTour();
        }

        afficherResultatFinal();
    }

    /**
     * Gestion d’un tour de jeu avec :
     *  - lecture du coup
     *  - vérification
     *  - prévisualisation
     *  - confirmation
     */
    protected void jouerTour() {
        affichage.afficherTourJoueur(joueurCourant);
        boolean coupConfirme = false;

        while (!coupConfirme) {
            try {
                // Lire l'action
                String actionStr = lectureEntree.lireAction(joueurCourant);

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

                // =========================
                // 🎯 1️⃣ → PRÉVISUALISATION
                // =========================

                // Afficher l'aperçu avec le pion temporaire en évidence
                affichage.afficherApercuCoup(etatJeu.obtenirPlateau(), position, joueurCourant.getSymbole());

                affichage.afficherMessage(
                        "Confirmer le coup ? (Entrée = OUI / autre = NON)");
                String confirmation = lectureEntree.lireAction(joueurCourant);

                if (confirmation.isEmpty()) {
                    // ======================
                    // ✔️ 2️⃣ → CONFIRMÉ
                    // ======================
                    etatJeu.mettreAJourEtat(position, joueurCourant.getSymbole());
                    affichage.afficherMessage("✓ Coup joué avec succès !");
                    affichage.afficherMessage("");
                    coupConfirme = true;

                } else {
                    // ======================

                    // ======================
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
            affichage.afficherGagnant(
                    gagnant,
                    etatJeu.obtenirPlateau(),
                    etatJeu.obtenirPositionsGagnantes()
            );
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
