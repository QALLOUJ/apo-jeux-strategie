package moteur;

import java.io.Serializable;

/**
 * Classe Joueur - Représente un joueur générique.
 * Classe de base pour JoueurHumain et JoueurIA.
 */
public class Joueur implements Serializable {
    private static final long serialVersionUID = 1L;

    private String nom;
    private char symbole;

    /**
     * Constructeur - Initialise un joueur avec son nom et symbole.
     * @param nom Le nom du joueur
     * @param symbole Le symbole du joueur (X ou O)
     */
    public Joueur(String nom, char symbole) {
        this.nom = nom;
        this.symbole = symbole;
    }

    /**
     * Retourne le nom du joueur.
     * @return Le nom du joueur
     */
    public String getNom() {
        return nom;
    }

    /**
     * Retourne le symbole du joueur.
     * @return Le symbole (X ou O)
     */
    public char getSymbole() {
        return symbole;
    }

    /**
     * Demande au joueur de choisir un coup.
     * À redéfinir dans les sous-classes (JoueurHumain, JoueurIA).
     * @param plateau Le plateau de jeu
     * @return L'action (coup) du joueur
     * @throws UnsupportedOperationException Si la méthode n'est pas implémentée
     */
    public String jouer(Plateau plateau) {
        throw new UnsupportedOperationException("Méthode jouer() non implémentée");
    }

    /**
     * Retourne la représentation textuelle du joueur.
     * @return La chaîne "nom (symbole)"
     */
    @Override
    public String toString() {
        return nom + " (" + symbole + ")";
    }
}