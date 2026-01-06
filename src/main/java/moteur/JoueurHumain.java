package moteur;

import java.io.Serializable;

/**
 * Classe JoueurHumain - Représente un joueur contrôlé par une personne.
 * Gère la saisie des coups avec confirmation optionnelle.
 */
public class JoueurHumain extends Joueur implements Serializable {
    private static final long serialVersionUID = 1L;

    private transient LectureEntree lectureEntree;

    /**
     * Constructeur - Initialise un joueur humain avec un système de lecture d'entrée.
     * @param nom Le nom du joueur
     * @param symbole Le symbole du joueur (X ou O)
     * @param lectureEntree Le système de lecture des coups
     */
    public JoueurHumain(String nom, char symbole, LectureEntree lectureEntree) {
        super(nom, symbole);
        this.lectureEntree = lectureEntree;
    }

    /**
     * Définit le système de lecture d'entrée.
     * Utile lors de la désérialisation.
     * @param lectureEntree Le système de lecture à utiliser
     */
    public void setLectureEntree(LectureEntree lectureEntree) {
        this.lectureEntree = lectureEntree;
    }

    /**
     * Nettoie le système de lecture (objet transient).
     * Appelé avant la sérialisation.
     */
    public void nettoyerTransient() {
        this.lectureEntree = null;
    }

    /**
     * Demande au joueur de saisir un coup avec confirmation optionnelle.
     * Boucle jusqu'à ce que le coup soit confirmé.
     * @param plateau Le plateau de jeu (non utilisé mais requis par l'interface)
     * @return L'action (coup) validée par le joueur
     */
    @Override
    public String jouer(Plateau plateau) {

        if (lectureEntree == null) {
            throw new IllegalStateException("LectureEntree non initialisée");
        }

        while (true) {
            // Demande du coup au joueur
            String action = lectureEntree.lireAction(this);

            // Demande de confirmation (si interface terminale)
            if (lectureEntree instanceof terminal.LectureEntreeTerminal let) {
                if (let.confirmerCoup()) {
                    return action; // Coup validé
                }
            } else {
                // Autre type d'entrée → validation directe (ex: réseau)
                return action;
            }
        }
    }

    /**
     * Retourne la représentation textuelle du joueur.
     * @return La chaîne du joueur parent
     */
    @Override
    public String toString() {
        return super.toString();
    }
}