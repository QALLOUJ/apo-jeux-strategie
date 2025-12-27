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
 *
 */
public abstract class MoteurDeJeu {
    /**
     * Le joueur qui doit jouer actuellement.
     */
    protected Joueur joueurCourant;

    /**
     * La liste des joueurs participant à la partie (2 joueurs).
     */
    protected List<Joueur> joueurs;

    /**
     * L'index du joueur courant dans la liste des joueurs (0 ou 1).
     */
    protected int indexJoueurCourant;

    /**
     * L'état actuel du jeu.
     */
    protected EtatJeu etatJeu;

    /**
     * L'interface d'affichage utilisée pour communiquer avec l'utilisateur.
     */
    protected Affichage affichage;

    /**
     * L'interface de lecture d'entrée pour récupérer les actions des joueurs.
     */
    protected LectureEntree lectureEntree;


    /**
     * Constructeur du moteur de jeu.
     * Initialise les joueurs et les interfaces de communication.
     *
     * @param joueur1 Le premier joueur
     * @param joueur2 Le deuxième joueur
     * @param affichage L'interface d'affichage à utiliser
     * @param lectureEntree L'interface de lecture d'entrée à utiliser
     */
    public MoteurDeJeu(Joueur joueur1, Joueur joueur2,
                       Affichage affichage, LectureEntree lectureEntree) {
        this.joueurs = new ArrayList<>();
        this.joueurs.add(joueur1);
        this.joueurs.add(joueur2);

        // Définir le premier joueur comme joueur courant
        this.indexJoueurCourant = 0;
        this.joueurCourant = joueurs.get(indexJoueurCourant);

        // Initialiser les interfaces de communication
        this.affichage = affichage;
        this.lectureEntree = lectureEntree;
    }


    /**
     * Démarre une nouvelle partie et gère son déroulement complet.
     * Cette méthode :
     * 1. Affiche un message de bienvenue
     * 2. Initialise l'état du jeu
     * 3. Lance la boucle principale du jeu
     * 4. Affiche le résultat final
     */
    public void demarrerJeu() {
        // Message de bienvenue
        affichage.afficherMessage("╔════════════════════════════════════════╗");
        affichage.afficherMessage("║       DÉBUT DE LA PARTIE !            ║");
        affichage.afficherMessage("╚════════════════════════════════════════╝");
        affichage.afficherMessage("");
        affichage.afficherMessage("Joueur 1 : " + joueurs.get(0).toString());
        affichage.afficherMessage("Joueur 2 : " + joueurs.get(1).toString());
        affichage.afficherMessage("");

        // Initialiser l'état du jeu (spécifique à chaque jeu)
        initialiserEtatJeu();

        // BOUCLE PRINCIPALE : Continuer tant que la partie n'est pas terminée
        while (!etatJeu.estPartieTerminee()) {
            // Afficher le plateau avant chaque tour
            affichage.afficherPlateau(etatJeu.obtenirPlateau());

            // Faire jouer un tour au joueur courant
            jouerTour();
        }

        // La partie est terminée, afficher le résultat
        afficherResultatFinal();
    }

    // ========== MÉTHODES PROTÉGÉES (utilisées en interne) ==========

    /**
     * Gère le tour d'un joueur.
     * Cette méthode :
     * 1. Affiche de qui c'est le tour
     * 2. Demande une action au joueur
     * 3. Valide l'action
     * 4. Applique l'action si elle est valide
     * 5. Redemande si l'action est invalide
     * 6. Change de joueur si la partie continue
     */
    protected void jouerTour() {
        // Afficher le tour du joueur courant
        affichage.afficherTourJoueur(joueurCourant);

        boolean coupValide = false;

        // BOUCLE DE VALIDATION : Continuer jusqu'à ce qu'un coup valide soit joué
        while (!coupValide) {
            try {
                // 1. Lire l'action du joueur (ex: "5" pour Tic-Tac-Toe)
                affichage.afficherMessage("Entrez votre action : ");
                String actionStr = lectureEntree.lireAction();

                // 2. Vérifier si l'action est valide
                if (!estActionValide(actionStr)) {
                    affichage.afficherMessage("❌ Action invalide ! Veuillez réessayer.");
                    affichage.afficherMessage("");
                    continue; // Redemander une action
                }

                // 3. Convertir l'action (String → Position)
                Position position = analyserAction(actionStr);

                // 4. Appliquer l'action sur l'état du jeu
                etatJeu.mettreAJourEtat(position, joueurCourant.getSymbole());

                // 5. Le coup est valide, sortir de la boucle
                coupValide = true;

                affichage.afficherMessage("✓ Coup joué avec succès !");
                affichage.afficherMessage("");

            } catch (NumberFormatException e) {
                affichage.afficherMessage("❌ Erreur : Veuillez entrer un nombre valide.");
                affichage.afficherMessage("");
            } catch (Exception e) {
                affichage.afficherMessage("❌ Erreur : " + e.getMessage());
                affichage.afficherMessage("");
            }
        }

        // Changer de joueur si la partie n'est pas terminée
        if (!etatJeu.estPartieTerminee()) {
            changerJoueur();
        }
    }

    /**
     * Change le joueur courant pour passer au joueur suivant.
     * Utilise l'opérateur modulo pour alterner entre les deux joueurs.
     */
    protected void changerJoueur() {
        // Passer à l'index suivant (0 → 1 ou 1 → 0)
        indexJoueurCourant = (indexJoueurCourant + 1) % joueurs.size();

        // Mettre à jour la référence au joueur courant
        joueurCourant = joueurs.get(indexJoueurCourant);
    }

    /**
     * Affiche le résultat final de la partie.
     * Détermine s'il y a un gagnant ou si la partie est nulle,
     * puis affiche le message approprié avec le plateau final.
     */
    protected void afficherResultatFinal() {
        // Obtenir le gagnant (null si partie nulle)
        Joueur gagnant = etatJeu.obtenirGagnant();

        if (gagnant != null) {
            // Un joueur a gagné
            affichage.afficherGagnant(gagnant, etatJeu.obtenirPlateau());
        } else if (etatJeu.estPartieNulle()) {
            // La partie est nulle
            affichage.afficherPlateau(etatJeu.obtenirPlateau());
            affichage.afficherPartieNulle();
        }
    }

    // ========== MÉTHODES ABSTRAITES (à implémenter par les sous-classes) ==========

    /**
     * Initialise l'état du jeu selon les règles spécifiques du jeu.
     * Chaque jeu doit créer son propre plateau et son propre état.
     *
     * Exemple pour Tic-Tac-Toe :
     * <pre>
     * protected void initialiserEtatJeu() {
     *     PlateauTicTacToe plateau = new PlateauTicTacToe();
     *     this.etatJeu = new EtatTicTacToe(plateau, joueurs, 3);
     * }
     * </pre>
     */
    protected abstract void initialiserEtatJeu();

    /**
     * Vérifie si une action (sous forme de chaîne) est valide selon les règles du jeu.
     *
     * @param action L'action à valider (ex: "5" pour la case 5 en Tic-Tac-Toe)
     * @return true si l'action est valide, false sinon
     *
     * Une action est généralement valide si :
     * - Elle respecte le format attendu (nombre, lettre, etc.)
     * - Elle correspond à un emplacement existant sur le plateau
     * - L'emplacement ciblé est disponible (case vide, colonne non pleine, etc.)
     */
    protected abstract boolean estActionValide(String action);

    /**
     * Convertit une action sous forme de chaîne en objet Position.
     * Cette méthode est appelée après que l'action ait été validée.
     *
     * @param action L'action à convertir (ex: "5" pour Tic-Tac-Toe)
     * @return La position correspondante
     *
     * Exemple pour Tic-Tac-Toe :
     * <pre>
     * protected Position analyserAction(String action) {
     *     int libelle = Integer.parseInt(action.trim());
     *     return new PositionTicTacToe(libelle);
     * }
     * </pre>
     */
    protected abstract Position analyserAction(String action);

    // ========== GETTERS (optionnels, utiles pour les tests) ==========

    /**
     * Obtient le joueur courant.
     * @return Le joueur dont c'est le tour
     */
    public Joueur obtenirJoueurCourant() {
        return joueurCourant;
    }

    /**
     * Obtient l'état du jeu.
     * @return L'état actuel du jeu
     */
    public EtatJeu obtenirEtatJeu() {
        return etatJeu;
    }

    /**
     * Obtient la liste des joueurs.
     * @return La liste des joueurs
     */
    public List<Joueur> obtenirJoueurs() {
        return joueurs;
    }
}