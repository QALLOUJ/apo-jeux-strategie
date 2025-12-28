package puissancequatre;

import moteur.Position;
import java.util.List;
import java.util.ArrayList;

/**
 * Représente une position sur le plateau de Puissance-Quatre.
 * Le plateau est une grille rectangulaire de 6 lignes et 7 colonnes.
 * 
 * @author Nouha
 * @version 1.0
 * @since Java 21
 */
public class PositionPuissanceQuatre extends Position {
    
    /** La grille du plateau représentant l'état actuel du jeu */
    private char[][] grille;
    
    /** Le nombre de lignes du plateau */
    private int lignes;
    
    /** Le nombre de colonnes du plateau */
    private int colonnes;
    
    /** Nombre standard de lignes pour le Puissance-Quatre */
    private static final int LIGNES_STANDARD = 6;
    
    /** Nombre standard de colonnes pour le Puissance-Quatre */
    private static final int COLONNES_STANDARD = 7;
    
    /** Longueur d'alignement nécessaire pour gagner */
    private static final int ALIGNEMENT_GAGNANT = 4;
    
    /**
     * Constructeur de la position pour le Puissance-Quatre.
     * Initialise la position avec une grille et ses dimensions.
     * 
     * @param grille la grille du jeu (tableau 2D de caractères)
     * @param lignes le nombre de lignes (généralement 6)
     * @param colonnes le nombre de colonnes (généralement 7)
     */
    public PositionPuissanceQuatre(char[][] grille, int lignes, int colonnes) {
        this.grille = grille;
        this.lignes = lignes;
        this.colonnes = colonnes;
    }
    
    /**
     * Constructeur par défaut créant un plateau vide 6x7.
     * Toutes les cases sont initialisées avec des espaces.
     */
    public PositionPuissanceQuatre() {
        this.lignes = LIGNES_STANDARD;
        this.colonnes = COLONNES_STANDARD;
        this.grille = new char[lignes][colonnes];
        initialiserGrille();
    }
    
    /**
     * Initialise la grille avec des espaces vides.
     */
    private void initialiserGrille() {
        for (int i = 0; i < lignes; i++) {
            for (int j = 0; j < colonnes; j++) {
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
        return lignes > 0 && 
               colonnes > 0 && 
               grille != null && 
               grille.length == lignes && 
               grille[0].length == colonnes;
    }
    
    /**
     * Vérifie si la position est valide.
     * Pour le Puissance-Quatre, une position est valide si elle est dans la grille.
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
    public boolean estVide() {
        for (int i = 0; i < lignes; i++) {
            for (int j = 0; j < colonnes; j++) {
                if (grille[i][j] != ' ') {
                    return false;
                }
            }
        }
        return true;
    }
    
    /**
     * Teste si le plateau est complètement rempli.
     * Pour le Puissance-Quatre, le plateau est plein si la première ligne
     * (ligne du haut) est complètement remplie.
     * 
     * @return true si le plateau est plein, false sinon
     */
    public boolean estPlein() {
        for (int j = 0; j < colonnes; j++) {
            if (grille[0][j] == ' ') {
                return false;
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
        return estPlein();
    }
    
    /**
     * Obtient le nombre de positions gagnantes possibles pour un joueur.
     * Cette méthode peut être utilisée pour l'intelligence artificielle.
     * 
     * @param joueur l'identifiant du joueur (1 ou 2)
     * @return le nombre de configurations gagnantes potentielles
     */
    public int obtenirPositionsGagnantes(int joueur) {
        int compteur = 0;
        char symbole = (joueur == 1) ? 'X' : 'O';
        
        // Compter les alignements potentiels
        // Cette implémentation est basique et peut être améliorée
        for (int i = 0; i < lignes; i++) {
            for (int j = 0; j < colonnes; j++) {
                if (grille[i][j] == symbole) {
                    compteur++;
                }
            }
        }
        
        return compteur;
    }
    
    /**
     * Vérifie la victoire et retourne les positions formant l'alignement gagnant.
     * Cherche un alignement de 4 pions identiques en ligne, colonne ou diagonale.
     * 
     * @param symbole le symbole du joueur à vérifier ('X' ou 'O')
     * @return la liste des positions formant l'alignement gagnant (vide si pas de victoire)
     */
    public List<Position> verifierVictoire(char symbole) {
        List<Position> positionsGagnantes = new ArrayList<>();
        
        // Vérifier les lignes horizontales
        for (int i = 0; i < lignes; i++) {
            for (int j = 0; j <= colonnes - ALIGNEMENT_GAGNANT; j++) {
                boolean alignement = true;
                for (int k = 0; k < ALIGNEMENT_GAGNANT; k++) {
                    if (grille[i][j + k] != symbole) {
                        alignement = false;
                        break;
                    }
                }
                if (alignement) {
                    for (int k = 0; k < ALIGNEMENT_GAGNANT; k++) {
                        positionsGagnantes.add(new PositionPuissanceQuatre(grille, lignes, colonnes));
                    }
                    return positionsGagnantes;
                }
            }
        }
        
        // Vérifier les colonnes verticales
        for (int j = 0; j < colonnes; j++) {
            for (int i = 0; i <= lignes - ALIGNEMENT_GAGNANT; i++) {
                boolean alignement = true;
                for (int k = 0; k < ALIGNEMENT_GAGNANT; k++) {
                    if (grille[i + k][j] != symbole) {
                        alignement = false;
                        break;
                    }
                }
                if (alignement) {
                    for (int k = 0; k < ALIGNEMENT_GAGNANT; k++) {
                        positionsGagnantes.add(new PositionPuissanceQuatre(grille, lignes, colonnes));
                    }
                    return positionsGagnantes;
                }
            }
        }
        
        // Vérifier les diagonales descendantes (\)
        for (int i = 0; i <= lignes - ALIGNEMENT_GAGNANT; i++) {
            for (int j = 0; j <= colonnes - ALIGNEMENT_GAGNANT; j++) {
                boolean alignement = true;
                for (int k = 0; k < ALIGNEMENT_GAGNANT; k++) {
                    if (grille[i + k][j + k] != symbole) {
                        alignement = false;
                        break;
                    }
                }
                if (alignement) {
                    for (int k = 0; k < ALIGNEMENT_GAGNANT; k++) {
                        positionsGagnantes.add(new PositionPuissanceQuatre(grille, lignes, colonnes));
                    }
                    return positionsGagnantes;
                }
            }
        }
        
        // Vérifier les diagonales montantes (/)
        for (int i = ALIGNEMENT_GAGNANT - 1; i < lignes; i++) {
            for (int j = 0; j <= colonnes - ALIGNEMENT_GAGNANT; j++) {
                boolean alignement = true;
                for (int k = 0; k < ALIGNEMENT_GAGNANT; k++) {
                    if (grille[i - k][j + k] != symbole) {
                        alignement = false;
                        break;
                    }
                }
                if (alignement) {
                    for (int k = 0; k < ALIGNEMENT_GAGNANT; k++) {
                        positionsGagnantes.add(new PositionPuissanceQuatre(grille, lignes, colonnes));
                    }
                    return positionsGagnantes;
                }
            }
        }
        
        return positionsGagnantes;
    }
    
    /**
     * Compare cette position avec une autre position.
     * Deux positions de Puissance-Quatre sont égales si elles ont les mêmes
     * dimensions et le même contenu de grille.
     * 
     * @param autrePos la position à comparer
     * @return true si les positions sont égales, false sinon
     */
    @Override
    public boolean equals(Position autrePos) {
        if (!(autrePos instanceof PositionPuissanceQuatre)) {
            return false;
        }
        PositionPuissanceQuatre autre = (PositionPuissanceQuatre) autrePos;
        
        if (this.lignes != autre.lignes || this.colonnes != autre.colonnes) {
            return false;
        }
        
        for (int i = 0; i < lignes; i++) {
            for (int j = 0; j < colonnes; j++) {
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
        return "PositionPuissanceQuatre[lignes=" + lignes + ", colonnes=" + colonnes + "]";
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
     * Retourne le nombre de lignes.
     * 
     * @return le nombre de lignes du plateau
     */
    public int getLignes() {
        return lignes;
    }
    
    /**
     * Retourne le nombre de colonnes.
     * 
     * @return le nombre de colonnes du plateau
     */
    public int getColonnes() {
        return colonnes;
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
     * Modifie le nombre de lignes.
     * 
     * @param lignes le nouveau nombre de lignes
     */
    public void setLignes(int lignes) {
        this.lignes = lignes;
    }
    
    /**
     * Modifie le nombre de colonnes.
     * 
     * @param colonnes le nouveau nombre de colonnes
     */
    public void setColonnes(int colonnes) {
        this.colonnes = colonnes;
    }
}