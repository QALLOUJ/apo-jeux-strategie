package tictactoe;

import moteur.Position;

/**
 * Classe PositionTicTacToe - Représente une position dans Tic-Tac-Toe.
 * Une position est un numéro de case entre 1 et 9.
 */
public class PositionTicTacToe extends Position {

    private final int numPosition; // 1 → 9

    /**
     * Constructeur - Initialise une position avec son numéro.
     * @param numPosition Le numéro de la case (1-9)
     */
    public PositionTicTacToe(int numPosition) {
        this.numPosition = numPosition;
    }

    /**
     * Retourne le numéro de la position.
     * @return Le numéro de la case (1-9)
     */
    public int getNumPosition() {
        return numPosition;
    }

    /**
     * Vérifie si la position est valide.
     * @return true si numéro entre 1 et 9, false sinon
     */
    @Override
    public boolean estValide() {
        return numPosition >= 1 && numPosition <= 9;
    }

    /**
     * Retourne la représentation textuelle de la position.
     * @return La chaîne "Case = X" où X est le numéro
     */
    @Override
    public String toString() {
        return "Case = " + numPosition;
    }
}