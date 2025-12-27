package moteur;

/**
 * Représente un joueur avec son nom et son symbole.
 */
public class Joueur {
    private String nom;
    private char symbole;

    /**
     * Constructeur d'un joueur.
     * @param nom Le nom du joueur
     * @param symbole Le symbole du joueur (X ou O)
     */
    public Joueur(String nom, char symbole) {
        this.nom = nom;
        this.symbole = symbole;
    }

    /**
     * Obtient le nom du joueur.
     * @return Le nom du joueur
     */
    public String getNom() {
        return nom;
    }

    /**
     * Obtient le symbole du joueur.
     * @return Le symbole du joueur
     */
    public char getSymbole() {
        return symbole;
    }

    @Override
    public String toString() {
        return nom + " (" + symbole + ")";
    }
}