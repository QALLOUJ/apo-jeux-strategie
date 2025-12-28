package tictactoe;

import moteur.EtatJeu;
import moteur.Plateau;
import moteur.Position;

/**
 * Représente l'état d'une partie de Tic-Tac-Toe.
 * Gère la logique spécifique au jeu de Tic-Tac-Toe, notamment
 * la détection des victoires et des matchs nuls.
 * 
 * @author Nouha
 * @version 1.0
 * @since Java 21
 */
public class EtatTicTacToe extends EtatJeu {
    
    /** Longueur d'alignement nécessaire pour gagner au Tic-Tac-Toe */
    private static final int ALIGNEMENT_GAGNANT = 3;
    
    /** Taille du plateau (3x3) */
    private static final int TAILLE = 3;
    
    /**
     * Constructeur de l'état du Tic-Tac-Toe.
     * Initialise l'état avec un plateau de Tic-Tac-Toe.
     * 
     * @param plateau le plateau de jeu de Tic-Tac-Toe
     */
    public EtatTicTacToe(Plateau plateau) {
        super(plateau);
    }
    
    /**
     * Obtient la position gagnante s'il y en a une.
     * Parcourt toutes les combinaisons possibles (lignes, colonnes, diagonales)
     * pour trouver un alignement de 3 pions identiques.
     * 
     * @return la position gagnante, ou null si aucune victoire détectée
     */
    @Override
    public Position obtenirPositionGagnante() {
        PlateauTicTacToe plateauTTT = (PlateauTicTacToe) plateau;
        char[][] grille = plateauTTT.getGrille();
        int taille = plateauTTT.getTaille();
        
        // Vérifier les lignes horizontales
        for (int i = 0; i < taille; i++) {
            if (grille[i][0] != ' ' && 
                grille[i][0] == grille[i][1] && 
                grille[i][1] == grille[i][2]) {
                return new PositionTicTacToe(grille, taille);
            }
        }
        
        // Vérifier les colonnes verticales
        for (int j = 0; j < taille; j++) {
            if (grille[0][j] != ' ' && 
                grille[0][j] == grille[1][j] && 
                grille[1][j] == grille[2][j]) {
                return new PositionTicTacToe(grille, taille);
            }
        }
        
        // Vérifier diagonale principale (\)
        if (grille[0][0] != ' ' && 
            grille[0][0] == grille[1][1] && 
            grille[1][1] == grille[2][2]) {
            return new PositionTicTacToe(grille, taille);
        }
        
        // Vérifier diagonale secondaire (/)
        if (grille[0][2] != ' ' && 
            grille[0][2] == grille[1][1] && 
            grille[1][1] == grille[2][0]) {
            return new PositionTicTacToe(grille, taille);
        }
        
        return null; // Pas de gagnant trouvé
    }
    
    /**
     * Place un pion à une position donnée sur le plateau de Tic-Tac-Toe.
     * 
     * @param position la position où placer le pion
     * @param symbole le symbole du joueur ('X' ou 'O')
     * @param c caractère supplémentaire (non utilisé pour le Tic-Tac-Toe)
     */
    @Override
    public void placerPionPosition(Position position, char symbole, char c) {
        if (position instanceof PositionTicTacToe) {
            PositionTicTacToe posTTT = (PositionTicTacToe) position;
            PlateauTicTacToe plateauTTT = (PlateauTicTacToe) plateau;
            
            // La logique de placement sera gérée par le plateau
            // Cette méthode sert d'interface entre l'état et le plateau
        }
    }
    
    /**
     * Teste si le plateau de Tic-Tac-Toe est vide.
     * Un plateau vide signifie qu'aucun pion n'a encore été placé.
     * 
     * @return true si le plateau est vide, false sinon
     */
    @Override
    public boolean testVide() {
        if (plateau instanceof PlateauTicTacToe) {
            PlateauTicTacToe plateauTTT = (PlateauTicTacToe) plateau;
            return plateauTTT.estVide();
        }
        return false;
    }
    
    /**
     * Teste si le plateau de Tic-Tac-Toe est plein.
     * Un plateau plein signifie que toutes les cases sont occupées.
     * 
     * @return true si le plateau est plein, false sinon
     */
    @Override
    public boolean testPlein() {
        if (plateau instanceof PlateauTicTacToe) {
            PlateauTicTacToe plateauTTT = (PlateauTicTacToe) plateau;
            return plateauTTT.estPlein();
        }
        return false;
    }
    
    /**
     * Vérifie si la partie de Tic-Tac-Toe est nulle.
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
     * Un gagnant est détecté s'il existe un alignement de 3 pions identiques.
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
     * @return true si une victoire en ligne est détectée, false sinon
     */
    public boolean estVictoireEnLigne(char symbole) {
        PlateauTicTacToe plateauTTT = (PlateauTicTacToe) plateau;
        char[][] grille = plateauTTT.getGrille();
        
        for (int i = 0; i < TAILLE; i++) {
            if (grille[i][0] == symbole && 
                grille[i][1] == symbole && 
                grille[i][2] == symbole) {
                return true;
            }
        }
        return false;
    }
    
    /**
     * Vérifie s'il y a une victoire en colonne pour un symbole donné.
     * 
     * @param symbole le symbole du joueur à vérifier ('X' ou 'O')
     * @return true si une victoire en colonne est détectée, false sinon
     */
    public boolean estVictoireEnColonne(char symbole) {
        PlateauTicTacToe plateauTTT = (PlateauTicTacToe) plateau;
        char[][] grille = plateauTTT.getGrille();
        
        for (int j = 0; j < TAILLE; j++) {
            if (grille[0][j] == symbole && 
                grille[1][j] == symbole && 
                grille[2][j] == symbole) {
                return true;
            }
        }
        return false;
    }
    
    /**
     * Vérifie s'il y a une victoire en diagonale pour un symbole donné.
     * 
     * @param symbole le symbole du joueur à vérifier ('X' ou 'O')
     * @return true si une victoire en diagonale est détectée, false sinon
     */
    public boolean estVictoireEnDiagonale(char symbole) {
        PlateauTicTacToe plateauTTT = (PlateauTicTacToe) plateau;
        char[][] grille = plateauTTT.getGrille();
        
        // Diagonale principale (\)
        boolean diagPrincipale = (grille[0][0] == symbole && 
                                  grille[1][1] == symbole && 
                                  grille[2][2] == symbole);
        
        // Diagonale secondaire (/)
        boolean diagSecondaire = (grille[0][2] == symbole && 
                                  grille[1][1] == symbole && 
                                  grille[2][0] == symbole);
        
        return diagPrincipale || diagSecondaire;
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
            return "EtatTicTacToe[Victoire détectée]";
        } else if (estPartieNulle()) {
            return "EtatTicTacToe[Match nul]";
        } else {
            return "EtatTicTacToe[Partie en cours]";
        }
    }
}