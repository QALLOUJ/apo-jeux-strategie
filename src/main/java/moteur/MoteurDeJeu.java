package moteur;

import java.io.Serializable;
import java.util.List;
import java.util.ArrayList;
import terminal.AffichageTerminal;

/**
 * Moteur générique pour jeux au tour par tour
 * Implémente Serializable pour supporter la sauvegarde/chargement
 */
public abstract class MoteurDeJeu implements Serializable {
    private static final long serialVersionUID = 1L;

    protected Joueur joueurCourant;
    protected List<Joueur> joueurs;
    protected int indexJoueurCourant;
    protected EtatJeu etatJeu;

    protected transient Affichage affichage;
    protected transient LectureEntree lectureEntree;

    protected int[] scores;

    // Informations de suivi des parties
    protected int nbPartiesTotal;
    protected int partieActuelle;
    protected int indexJoueurQuiCommence;

    public MoteurDeJeu(Joueur joueur1, Joueur joueur2,
                       Affichage affichage, LectureEntree lectureEntree) {

        this.joueurs = new ArrayList<>();
        this.joueurs.add(joueur1);
        this.joueurs.add(joueur2);

        this.indexJoueurCourant = 0;
        this.joueurCourant = joueurs.get(indexJoueurCourant);

        this.affichage = affichage;
        this.lectureEntree = lectureEntree;

        this.scores = new int[2];
        this.indexJoueurQuiCommence = 0;
    }

    /**
     * Reconnecter les objets transient (affichage, lectureEntree) après chargement
     */
    public void reconnecterInterfaces(Affichage affichage, LectureEntree lectureEntree) {
        this.affichage = affichage;
        this.lectureEntree = lectureEntree;

        // Reconnecter les joueurs humains
        for (Joueur j : joueurs) {
            if (j instanceof JoueurHumain) {
                ((JoueurHumain) j).setLectureEntree(lectureEntree);
            }
        }
    }

    public void demarrerJeu() {
        affichage.afficherMessage("Joueur 1 : " + joueurs.get(0));
        affichage.afficherMessage("Joueur 2 : " + joueurs.get(1));
        affichage.afficherMessage("");

        nbPartiesTotal = ((AffichageTerminal) affichage).demanderNbParties();
        partieActuelle = 1;
        indexJoueurQuiCommence = 0;

        for (int partie = 1; partie <= nbPartiesTotal; partie++) {

            affichage.afficherMessage("=== Partie " + partie + " / " + nbPartiesTotal + " ===");
            initialiserEtatJeu();

            indexJoueurCourant = indexJoueurQuiCommence;
            joueurCourant = joueurs.get(indexJoueurCourant);

            affichage.afficherMessage(joueurCourant.getNom() +
                    " (" + joueurCourant.getSymbole() + ") commence !");
            affichage.afficherMessage("");

            partieActuelle = partie;

            while (!etatJeu.estPartieTerminee()) {
                affichage.afficherPlateau(etatJeu.obtenirPlateau());
                jouerTour();
            }

            afficherResultatFinal();

            Joueur gagnant = etatJeu.obtenirGagnant();
            if (gagnant != null) {
                int idx = joueurs.indexOf(gagnant);
                scores[idx]++;
            }

            affichage.afficherMessage(
                    "Score : " + joueurs.get(0).getNom() + " = " + scores[0]
                            + " | " + joueurs.get(1).getNom() + " = " + scores[1]);
            affichage.afficherMessage("");

            indexJoueurQuiCommence = (indexJoueurQuiCommence + 1) % 2;
        }

        affichage.afficherMessage("=== Session terminée ===");
        ((AffichageTerminal) affichage)
                .afficherVainqueurSession(
                        joueurs.get(0), scores[0],
                        joueurs.get(1), scores[1]);

        // Supprimer la sauvegarde puisque la session est terminée
        Sauvegarde.supprimerSauvegarde();
    }

    protected void jouerTour() {
        affichage.afficherTourJoueur(joueurCourant);
        boolean coupConfirme = false;

        while (!coupConfirme) {
            try {
                String actionStr;

                if (joueurCourant instanceof JoueurIA) {
                    actionStr = joueurCourant.jouer(etatJeu.obtenirPlateau());
                    affichage.afficherMessage("IA joue : " + actionStr);
                } else {
                    actionStr = lectureEntree.lireAction(joueurCourant);
                }


                if (actionStr.equalsIgnoreCase("save")) {
                    affichage.afficherMessage(" Sauvegarde en cours...");
                    affichage.afficherMessage(" Partie sauvegardée avec succès !");
                    affichage.afficherMessage("À bientôt ! Vous pourrez reprendre la partie au prochain lancement.");
                    Sauvegarde.sauvegarder(this);
                    System.exit(0);
                }

                if (!estActionValide(actionStr)) {
                    affichage.afficherMessage(" Action invalide !");
                    continue;
                }

                Position position = analyserAction(actionStr);

                if (!etatJeu.obtenirPlateau().estPositionValide(position)
                        || !etatJeu.obtenirPlateau().estVide(position)) {
                    affichage.afficherMessage(" Coup impossible !");
                    continue;
                }

                // Pour l'IA, jouer directement sans confirmation
                if (joueurCourant instanceof JoueurIA) {
                    etatJeu.mettreAJourEtat(position, joueurCourant.getSymbole());
                    affichage.afficherMessage("✓ Coup joué !");
                    coupConfirme = true;
                } else {
                    // Pour les humains, montrer l'aperçu et demander confirmation
                    affichage.afficherApercuCoup(
                            etatJeu.obtenirPlateau(),
                            position,
                            joueurCourant.getSymbole()
                    );




                    boolean confirme = true; // par défaut, si pas terminal
                    if (lectureEntree instanceof terminal.LectureEntreeTerminal let) {
                        confirme = let.confirmerCoup(); // affiche le bon message
                    }

                    if (confirme) {
                        etatJeu.mettreAJourEtat(position, joueurCourant.getSymbole());
                        affichage.afficherMessage("✓ Coup joué !");
                        coupConfirme = true;
                    } else {
                        affichage.afficherMessage("↩ Coup annulé");
                    }

                }

            } catch (Exception e) {
                affichage.afficherMessage(" Erreur : " + e.getMessage());
            }
        }

        if (!etatJeu.estPartieTerminee()) changerJoueur();
    }

    protected void changerJoueur() {
        indexJoueurCourant = (indexJoueurCourant + 1) % joueurs.size();
        joueurCourant = joueurs.get(indexJoueurCourant);
    }

    protected void afficherResultatFinal() {
        Joueur gagnant = etatJeu.obtenirGagnant();
        if (gagnant != null) {
            List<Position> pos = etatJeu.obtenirPositionsGagnantes();
            affichage.afficherGagnant(gagnant, etatJeu.obtenirPlateau(), pos);
        } else if (etatJeu.estPartieNulle()) {
            affichage.afficherPlateau(etatJeu.obtenirPlateau());
            affichage.afficherPartieNulle();
        }
    }

    /**
     * Nettoie les objets transient avant sauvegarde
     */
    public void nettoyerTransient() {
        this.affichage = null;
        this.lectureEntree = null;

        // Aussi nettoyer les transient des joueurs humains
        for (Joueur j : joueurs) {
            if (j instanceof JoueurHumain) {
                ((JoueurHumain) j).nettoyerTransient();
            }
        }
    }

    /**
     * Reprend une partie sauvegardée sans réinitialiser l'état du jeu
     * Utilisée quand on charge une sauvegarde
     */
    public void reprendrePartie() {
        affichage.afficherMessage("Joueur 1 : " + joueurs.get(0));
        affichage.afficherMessage("Joueur 2 : " + joueurs.get(1));
        affichage.afficherMessage("");

        // Afficher les informations de la session
        affichage.afficherMessage(" REPRISE DE SESSION");
        affichage.afficherMessage("─".repeat(50));
        affichage.afficherMessage("Nombre total de parties : " + nbPartiesTotal);
        affichage.afficherMessage("Partie en cours : " + partieActuelle + " / " + nbPartiesTotal);
        affichage.afficherMessage("");
        affichage.afficherMessage(" SCORE ACTUEL :");
        affichage.afficherMessage("  " + joueurs.get(0).getNom() + " = " + scores[0] + " point(s)");
        affichage.afficherMessage("  " + joueurs.get(1).getNom() + " = " + scores[1] + " point(s)");
        affichage.afficherMessage("─".repeat(50));
        affichage.afficherMessage(" Reprise de la partie sauvegardée...");
        affichage.afficherMessage("");

        // Boucle pour finir les parties restantes
        for (int partie = partieActuelle; partie <= nbPartiesTotal; partie++) {

            if (partie > partieActuelle) {
                // Nouvelle partie (pas la première reprise)
                affichage.afficherMessage("");
                affichage.afficherMessage("=== Partie " + partie + " / " + nbPartiesTotal + " ===");
                initialiserEtatJeu();

                // Alterner qui commence
                indexJoueurQuiCommence = (indexJoueurQuiCommence + 1) % 2;
                indexJoueurCourant = indexJoueurQuiCommence;
                joueurCourant = joueurs.get(indexJoueurCourant);

                affichage.afficherMessage(joueurCourant.getNom() +
                        " (" + joueurCourant.getSymbole() + ") commence !");
                affichage.afficherMessage("");
            }

            // Continue la partie sans reinitialiser si c'est la première (reprise)
            while (!etatJeu.estPartieTerminee()) {
                affichage.afficherPlateau(etatJeu.obtenirPlateau());
                jouerTour();
            }

            afficherResultatFinal();

            Joueur gagnant = etatJeu.obtenirGagnant();
            if (gagnant != null) {
                int idx = joueurs.indexOf(gagnant);
                scores[idx]++;
            }

            affichage.afficherMessage(
                    "Score : " + joueurs.get(0).getNom() + " = " + scores[0]
                            + " | " + joueurs.get(1).getNom() + " = " + scores[1]);
            affichage.afficherMessage("");

            partieActuelle = partie;
        }

        affichage.afficherMessage("=== Session terminée ===");
        ((AffichageTerminal) affichage)
                .afficherVainqueurSession(
                        joueurs.get(0), scores[0],
                        joueurs.get(1), scores[1]);

        // Supprimer la sauvegarde puisque la session est terminée
        Sauvegarde.supprimerSauvegarde();
    }

    protected abstract void initialiserEtatJeu();
    protected abstract boolean estActionValide(String action);
    protected abstract Position analyserAction(String action);

    public EtatJeu obtenirEtatJeu() { return etatJeu; }
    public void setAffichage(Affichage affichage) {
        this.affichage = affichage;
    }
    public void setLectureEntree(LectureEntree lectureEntree) {
        this.lectureEntree = lectureEntree;
    }
    public List<Joueur> getJoueurs() {
        return joueurs;
    }
}