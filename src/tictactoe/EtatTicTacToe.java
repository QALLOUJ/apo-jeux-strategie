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
        
        // Vérifier les lignes
        for (int i = 0; i < taille; i++) {
            if (grille[i][0] != ' ' && 
                grille[i][0] == grille[i][1] && 
                grille[i][1] == grille[i][2]) {
                return new PositionTicTacToe(grille, taille);
            }
        }
        
        // Vérifier les colonnes
        for (int j = 0; j < taille; j++) {
            if (grille[0][j] != ' ' && 
                grille[0][j] == grille[1][j] && 
                grille[1][j] == grille[2][j]) {
                return new PositionTicTacToe(grille, taille);
            }
        }
        
        // Vérifier diagonale principale
        if (grille[0][0] != ' ' && 
            grille[0][0] == grille[1][1] && 
            grille[1][1] == grille[2][2]) {
            return new PositionTicTacToe(grille, taille);
        }
        
        // Vérifier diagonale secondaire
        if (grille[0][2] != ' ' && 
            grille[0][2] == grille[1][1] && 
            grille[1][1] == grille[2][0]) {
            return new PositionTicTacToe(grille, taille);
        }
        
        return null; // Pas de gagn