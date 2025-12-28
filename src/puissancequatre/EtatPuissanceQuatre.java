package puissancequatre;

import moteur.EtatJeu;
import moteur.Plateau;
import moteur.Position;

/**
 * Représente l'état d'une partie de Puissance-Quatre.
 * Gère la logique spécifique au jeu de Puissance-Quatre, notamment
 * la détection des victoires par alignement de 4 pions.
 * 
 * @author Nouha
 * @version 1.0
 * @since Java 21
 */
public class EtatPuissanceQuatre extends EtatJeu {
    
    /** Longueur d'alignement nécessaire pour gagner au Puissance-Quatre */
    private static final int ALIGNEMENT_GAGNANT = 4;
    
    /** Nombre de lignes standard du plateau */
    private static final int LIGNES = 6;
    
    /** Nombre de colonnes standard du plateau */
    private static final int COLONNES = 7;
    
    /**
     * Constructeur de l'état du Puissance-Quatre.
     * Initialise l'état avec un plateau de Puissance-Quatre.
     * 
     * @param plateau le plateau de jeu de Puissance-Quatre
     */
    public EtatPuissanceQuatre(Plateau plateau) {
        super(plateau);
    }
    
    /**
     * Obtient la position gagnante s'il y en a une.
     * Parcourt toutes les combinaisons possibles (horizontales, verticales, 
     * diagonales) pour trouver un alignement de 4 pions identiques.
     * 
     * @return la position gagnante, ou null si aucune victoire détectée
     */
    @Override
    public Position obtenirPositionGagnante() {
        PlateauPuissanceQuatre plateauP4 = (PlateauPuissanceQuatre) plateau;
        char[][] grille = plateauP4.getGrille();
        int lignes = plateauP4.getLignes();
        int colonnes = plateauP4.getColonnes();
        
        // Vérifier les alignements horizontaux (→)
        for (int i = 0; i < lignes; i++) {
            for (int j = 0; j <= colonnes - ALIGNEMENT_GAGNANT; j++) {
                char symbole = grille[i][j];
                if (symbole != ' ') {
                    boolean alignement = true;
                    for (int k = 1; k < ALIGNEMENT_GAGNANT; k++) {
                        if (grille[i][j + k] != symbole) {
                            alignement = false;
                            break;
                        }
                    }
                    if (alignement) {
                        return new PositionPuissanceQuatre(grille, lignes, colonnes);
                    }
                }
            }
        }
        
        // Vérifier les alignements verticaux (↓)
        for (int j = 0; j < colonnes; j++) {
            for (int i = 0; i <= lignes - ALIGNEMENT_GAGNANT; i++) {
                char symbole = grille[i][j];
                if (symbole != ' ') {
                    boolean alignement = true;
                    for (int k = 1; k < ALIGNEMENT_GAGNANT; k++) {
                        if (grille[i + k][j] != symbole) {
                            alignement = false;
                            break;
                        }
                    }
                    if (alignement) {
                        return new PositionPuissanceQuatre(grille, lignes, colonnes);
                    }
                }
            }
        }
        
        // Vérifier les diagonales descendantes (\)
        for (int i = 0; i <= lignes - ALIGNEMENT_GAGNANT; i++) {
            for (int j = 0; j <= colonnes - ALIGNEMENT_GAGNANT; j++) {
                char symbole = grille[i][j];
                if (symbole != ' ') {
                    boolean alignement = true;
                    for (int k = 1; k < ALIGNEMENT_GAGNANT; k++) {
                        if (grille[i + k][j + k] != symbole) {
                            alignement = false;
                            break;
                        }
                    }
                    if (alignement) {
                        return new PositionPuissanceQuatre(grille, lignes, colonnes);
                    }
                }
            }
        }
        
        // Vérifier les diagonales montantes (/)
        for (int i = ALIGNEMENT_GAGNANT - 1; i < lignes; i++) {
            for (int j = 0; j <= colonnes - ALIGNEMENT_GAGNANT; j++) {
                char symbole = grille[i][j];
                if (symbole != ' ') {
                    boolean alignement = true;
                    for (int k = 1; k < ALIGNEMENT_GAGNANT; k++) {
                        if (grille[i - k][j + k] != symbole) {
                            alignement = false;
                            break;
                        }
                    }
                    if (alignement) {
                        return new PositionPuissanceQuatre(grille, lignes, colonnes);
                    }
                }
            }
        }
        
        return null; // Pas de gagnant trouvé
    }
    
    /**
     * Place un pion à une position donnée sur le plateau de Puissance-Quatre.
     * Le pion "tombe" dans la colonne spécifiée par la position.
     * 
     * @param position la position (colonne) où placer le pion
     * @param symbole le symbole du joueur ('X' ou 'O')
     * @param c caractère supplémentaire (non utilisé pour le Puissance-Quatre)
     */
    @Override
    public void placerPionPosition(Position position, char symbole, char c) {
        if (position instanceof PositionPuissanceQuatre) {
            PositionPuissanceQuatre posP4 = (PositionPuissanceQuatre) position;
            PlateauPuissanceQuatre plateauP4 = (PlateauPuissanceQuatre) plateau;
            
            // La logique de placement sera gérée par le plateau
            // Cette méthode sert d'interface entre l'état et le plateau
        }
    }
    
    /**
     * Teste si le plateau de Puissance-Quatre est vide.
     * Un plateau vide signifie qu'aucun pion n'a encore été placé.
     * 
     * @return true si le plateau est vide, false sinon
     */
    @Override
    public boolean testVide() {
        if (plateau instanceof PlateauPuissanceQuatre) {
            PlateauPuissanceQuatre plateauP4 = (PlateauPuissanceQuatre) plateau;
            return plateauP4.estVide();
        }
        return false;
    }
    
    /**
     * Teste si le plateau de Puissance-Quatre est plein.
     * Pour le Puissance-Quatre, le plateau est considéré plein quand
     * la première ligne (ligne du haut) est entièrement remplie.
     * 
     * @return true si le plateau est plein, false sinon
     */
    @Override
    public boolean testPlein() {
        if (plateau instanceof PlateauPuissanceQuatre) {
            PlateauPuissanceQuatre plateauP4 = (PlateauPuissanceQuatre) plateau;
            return plateauP4.estPlein();
        }
        return false;
    }
    
    /**
     * Vérifie si la partie de Puissance-Quatre est nulle.
     * Une partie est nulle si le plateau est plein et qu'il n'y a pas de gagnant.
     * 
     * @return true si la partie est nulle (match nul), false sinon
     */
    @Override
    public boolean estPartieNulle() {
        return testPlein() && obtenirPositionGagnante() == null;
    }
    
    /**
     * Vérifie s'il y a un gagnant dans la partie actuelle.
     * Un gagnant est détecté s'il existe un alignement de 4 pions identiques.
     * 
     * @return true s'il y a un gagnant, false sinon
     */
    public boolean aUnGagnant() {
        return obtenirPositionGagnante() != null;
    }
    
    /**
     * Vérifie si la partie est terminée (victoire ou match nul).
     * Une partie est terminée soit par une victoire, soit par un match nul.
     * 
     * @return true si la partie est terminée, false si elle continue
     */
    public boolean estPartieTerminee() {
        return aUnGagnant() || estPartieNulle();
    }
    
    /**
     * Vérifie s'il y a une victoire en ligne pour un symbole donné.
     * 
     * @param symbole le symbole du joueur à vérifier ('X' ou 'O')
     * @return true si une victoire horizontale est détectée, false sinon
     */
    public boolean estVictoireEnLigne(char symbole) {
        PlateauPuissanceQuatre plateauP4 = (PlateauPuissanceQuatre) plateau;
        char[][] grille = plateauP4.getGrille();
        int lignes = plateauP4.getLignes();
        int colonnes = plateauP4.getColonnes();
        
        for (int i = 0; i < lignes; i++) {
            for (int j = 0; j <= colonnes - ALIGNEMENT_GAGNANT; j++) {
                if (grille[i][j] == symbole) {
                    boolean alignement = true;
                    for (int k = 1; k < ALIGNEMENT_GAGNANT; k++) {
                        if (grille[i][j + k] != symbole) {
                            alignement = false;
                            break;
                        }
                    }
                    if (alignement) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
    
    /**
     * Vérifie s'il y a une victoire en colonne pour un symbole donné.
     * 
     * @param symbole le symbole du joueur à vérifier ('X' ou 'O')
     * @return true si une victoire verticale est détectée, false sinon
     */
    public boolean estVictoireEnColonne(char symbole) {
        PlateauPuissanceQuatre plateauP4 = (PlateauPuissanceQuatre) plateau;
        char[][] grille = plateauP4.getGrille();
        int lignes = plateauP4.getLignes();
        int colonnes = plateauP4.getColonnes();
        
        for (int j = 0; j < colonnes; j++) {
            for (int i = 0; i <= lignes - ALIGNEMENT_GAGNANT; i++) {
                if (grille[i][j] == symbole) {
                    boolean alignement = true;
                    for (int k = 1; k < ALIGNEMENT_GAGNANT; k++) {
                        if (grille[i + k][j] != symbole) {
                            alignement = false;
                            break;
                        }
                    }
                    if (alignement) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
    
    /**
     * Vérifie s'il y a une victoire en diagonale pour un symbole donné.
     * 
     * @param symbole le symbole du joueur à vérifier ('X' ou 'O')
     * @return true si une victoire diagonale est détectée, false sinon
     */
    public boolean estVictoireEnDiagonale(char symbole) {
        PlateauPuissanceQuatre plateauP4 = (PlateauPuissanceQuatre) plateau;
        char[][] grille = plateauP4.getGrille();
        int lignes = plateauP4.getLignes();
        int colonnes = plateauP4.getColonnes();
        
        // Vérifier diagonales descendantes (\)
        for (int i = 0; i <= lignes - ALIGNEMENT_GAGNANT; i++) {
            for (int j = 0; j <= colonnes - ALIGNEMENT_GAGNANT; j++) {
                if (grille[i][j] == symbole) {
                    boolean alignement = true;
                    for (int k = 1; k < ALIGNEMENT_GAGNANT; k++) {
                        if (grille[i + k][j + k] != symbole) {
                            alignement = false;
                            break;
                        }
                    }
                    if (alignement) {
                        return true;
                    }
                }
            }
        }
        
        // Vérifier diagonales montantes (/)
        for (int i = ALIGNEMENT_GAGNANT - 1; i < lignes; i++) {
            for (int j = 0; j <= colonnes - ALIGNEMENT_GAGNANT; j++) {
                if (grille[i][j] == symbole) {
                    boolean alignement = true;
                    for (int k = 1; k < ALIGNEMENT_GAGNANT; k++) {
                        if (grille[i - k][j + k] != symbole) {
                            alignement = false;
                            break;
                        }
                    }
                    if (alignement) {
                        return true;
                    }
                }
            }
        }
        
        return false;
    }
    
    /**
     * Retourne une représentation textuelle de l'état du jeu.
     * Utile pour le débogage.
     * 
     * @return une chaîne décrivant l'état actuel
     */
    @Override
    public String toString() {
        if (aUnGagnant()) {
            return "EtatPuissanceQuatre[Victoire détectée]";
        } else if (estPartieNulle()) {
            return "EtatPuissanceQuatre[Match nul]";
        } else {
            return "EtatPuissanceQuatre[Partie en cours]";
        }
    }
}