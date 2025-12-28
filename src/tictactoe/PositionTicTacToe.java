package tictactoe;

import moteur.Position;
import java.util.List;
import java.util.ArrayList;

/**
 * Représente une position sur le plateau de Tic-Tac-Toe.
 * Le plateau est une grille carrée de taille 3x3.
 * 
 * @author Nouha
 * @version 1.0
 * @since Java 21
 */
public class PositionTicTacToe extends Position {
    
    /** La grille du plateau représentant l'état actuel du jeu */
    private char[][] grille;
    
    /** La taille du plateau (3 pour un plateau 3x3) */
    private int taille;
    
    /** Taille standard du plateau de Tic-Tac-Toe */
    private static final int TAILLE_STANDARD = 3;
    
    /**
     * Constructeur de la position pour le Tic-Tac-Toe.
     * Initialise la position avec une grille et sa taille.
     * 
     * @param grille la grille du jeu (tableau 2D de caractères)
     * @param taille la taille de la grille (généralement 3)
     */
    public PositionTicTacToe(char[][] grille, int taille) {
        this.grille = grille;
        this.taille = taille;
    }
    
    /**
     * Constructeur par défaut créant un plateau vide 3x3.
     * Toutes les cases sont initialisées avec des espaces.
     */
    public PositionTicTacToe() {
        this.taille = TAILLE_STANDARD;
        this.grille = new char[taille][taille];
        initialiserGrille();
    }
    
    /**
     * Initialise la grille avec des espaces vides.
     */
    private void initialiserGrille() {
        for (int i = 0; i < taille; i++) {
            for (int j = 0; j < taille; j++) {
                grille[i][j] = ' ';
            }
        }
    }
    
    /**
     * Vérifie si la position est dans les limites de la grille.
     * Une position est dans la grille si la grille existe, n'est pas nulle,
     * et a les bonnes dimensions.
     * 
     * @return true si la position est dans la grille, false sinon
     */
    public boolean estDansLaGrille() {
        return taille > 0 && 
               grille != null && 
               grille.length == taille &&
               grille[0].length == taille;
    }
    
    /**
     * Vérifie si la position est valide.
     * Pour le Tic-Tac-Toe, une position est valide si elle est dans la grille.
     * 
     * @return true si la position est valide, false sinon
     */
    @Override
    public boolean estValide() {
        return estDansLaGrille();
    }
    
    /**
     * Teste si le plateau est complètement vide.
     * Un plateau est vide si toutes les cases contiennent des espaces.
     * 
     * @return true si le plateau est vide, false sinon
     */
    public boolean testVide() {
        for (int i = 0; i < taille; i++) {
            for (int j = 0; j < taille; j++) {
                if (grille[i][j] != ' ') {
                    return false;
                }
            }
        }
        return true;
    }
    
    /**
     * Teste si le plateau est complètement rempli.
     * Un plateau est plein si aucune case ne contient d'espace.
     * 
     * @return true si le plateau est plein, false sinon
     */
    public boolean testPlein() {
        for (int i = 0; i < taille; i++) {
            for (int j = 0; j < taille; j++) {
                if (grille[i][j] == ' ') {
                    return false;
                }
            }
        }
        return true;
    }
    
    /**
     * Vérifie si la partie est nulle (match nul).
     * Une partie est nulle si le plateau est plein et qu'il n'y a pas de gagnant.
     * 
     * @return true si la partie est nulle, false sinon
     */
    public boolean estPartieNulle() {
        return testPlein();
    }
    
    /**
     * Trouve et retourne les positions formant l'alignement gagnant.
     * Cette méthode identifie les trois cases alignées du symbole gagnant.
     * 
     * @param symbole le symbole du joueur gagnant ('X' ou 'O')
     * @return la liste des positions formant l'alignement gagnant
     */
    public List<Position> supprimerVictoire(char symbole) {
        List<Position> positionsGagnantes = new ArrayList<>();
        
        // Vérifier les lignes
        for (int i = 0; i < taille; i++) {
            if (grille[i][0] == symbole && 
                grille[i][1] == symbole && 
                grille[i][2] == symbole) {
                for (int j = 0; j < taille; j++) {
                    positionsGagnantes.add(new PositionTicTacToe(grille, taille));
                }
                return positionsGagnantes;
            }
        }
        
        // Vérifier les colonnes
        for (int j = 0; j < taille; j++) {
            if (grille[0][j] == symbole && 
                grille[1][j] == symbole && 
                grille[2][j] == symbole) {
                for (int i = 0; i < taille; i++) {
                    positionsGagnantes.add(new PositionTicTacToe(grille, taille));
                }
                return positionsGagnantes;
            }
        }
        
        // Vérifier diagonale principale
        if (grille[0][0] == symbole && 
            grille[1][1] == symbole && 
            grille[2][2] == symbole) {
            for (int i = 0; i < taille; i++) {
                positionsGagnantes.add(new PositionTicTacToe(grille, taille));
            }
            return positionsGagnantes;
        }
        
        // Vérifier diagonale secondaire
        if (grille[0][2] == symbole && 
            grille[1][1] == symbole && 
            grille[2][0] == symbole) {
            for (int i = 0; i < taille; i++) {
                positionsGagnantes.add(new PositionTicTacToe(grille, taille));
            }
            return positionsGagnantes;
        }
        
        return positionsGagnantes;
    }
    
    /**
     * Compare cette position avec une autre position.
     * Deux positions de Tic-Tac-Toe sont égales si elles ont la même taille
     * et le même contenu de grille.
     * 
     * @param autrePos la position à comparer
     * @return true si les positions sont égales, false sinon
     */
    @Override
    public boolean equals(Position autrePos) {
        if (!(autrePos instanceof PositionTicTacToe)) {
            return false;
        }
        PositionTicTacToe autre = (PositionTicTacToe) autrePos;
        
        if (this.taille != autre.taille) {
            return false;
        }
        
        for (int i = 0; i < taille; i++) {
            for (int j = 0; j < taille; j++) {
                if (this.grille[i][j] != autre.grille[i][j]) {
                    return false;
                }
            }
        }
        return true;
    }
    
    /**
     * Retourne une représentation textuelle de la position.
     * 
     * @return une chaîne décrivant la position
     */
    @Override
    public String toString() {
        return "PositionTicTacToe[taille=" + taille + "]";
    }
    
    /**
     * Retourne la grille du jeu.
     * 
     * @return la grille (tableau 2D de caractères)
     */
    public char[][] getGrille() {
        return grille;
    }
    
    /**
     * Retourne la taille du plateau.
     * 
     * @return la taille de la grille
     */
    public int getTaille() {
        return taille;
    }
    
    /**
     * Modifie la grille du jeu.
     * 
     * @param grille la nouvelle grille
     */
    public void setGrille(char[][] grille) {
        this.grille = grille;
    }
    
    /**
     * Modifie la taille du plateau.
     * 
     * @param taille la nouvelle taille
     */
    public void setTaille(int taille) {
        this.taille = taille;
    }
}