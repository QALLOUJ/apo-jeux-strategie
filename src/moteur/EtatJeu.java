package moteur;

/**
 * Classe abstraite représentant l'état d'une partie de jeu.
 * Gère les opérations communes liées à l'état du plateau et aux conditions de fin.
 * 
 * @author Nouha
 * @version 1.0
 * @since Java 21
 */
public abstract class EtatJeu {
    
    /** Le plateau de jeu sur lequel se déroule la partie */
    protected Plateau plateau;
    
    /**
     * Constructeur de l'état du jeu.
     * Initialise l'état avec un plateau de jeu spécifique.
     * 
     * @param plateau le plateau de jeu à associer à cet état
     */
    public EtatJeu(Plateau plateau) {
        this.plateau = plateau;
    }
    
    /**
     * Obtient la position gagnante s'il y en a une.
     * Cette méthode identifie et retourne la position du dernier coup
     * qui a mené à la victoire, ou null s'il n'y a pas de gagnant.
     * 
     * @return la position gagnante, ou null si aucune victoire détectée
     */
    public abstract Position obtenirPositionGagnante();
    
    /**
     * Place un pion à une position donnée sur le plateau.
     * Cette méthode effectue l'action de placement d'un pion et met à jour
     * l'état du jeu en conséquence.
     * 
     * @param position la position où placer le pion
     * @param symbole le symbole du joueur ('X' ou 'O')
     * @param c un caractère supplémentaire (peut être utilisé pour des cas spéciaux)
     */
    public abstract void placerPionPosition(Position position, char symbole, char c);
    
    /**
     * Teste si le plateau est complètement vide.
     * Un plateau vide signifie qu'aucun pion n'a encore été placé.
     * 
     * @return true si le plateau est vide, false sinon
     */
    public abstract boolean testVide();
    
    /**
     * Teste si le plateau est complètement rempli.
     * Un plateau plein signifie qu'il n'y a plus de cases disponibles.
     * 
     * @return true si le plateau est plein, false sinon
     */
    public abstract boolean testPlein();
    
    /**
     * Vérifie si la partie est nulle (match nul).
     * Une partie est généralement nulle si le plateau est plein
     * et qu'aucun joueur n'a gagné.
     * 
     * @return true si la partie est nulle, false sinon
     */
    public abstract boolean estPartieNulle();
    
    /**
     * Retourne le plateau de jeu associé à cet état.
     * 
     * @return le plateau de jeu
     */
    public Plateau getPlateau() {
        return plateau;
    }
    
    /**
     * Modifie le plateau de jeu associé à cet état.
     * 
     * @param plateau le nouveau plateau de jeu
     */
    public void setPlateau(Plateau plateau) {
        this.plateau = plateau;
    }
}