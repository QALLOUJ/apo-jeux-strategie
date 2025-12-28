package tictactoe;

import moteur.Position;

/**
 * Représente une position (un coup) dans le jeu Tic Tac Toe.
 * Ici une position = un numéro de case entre 1 et 9.
 */
public class PositionTicTacToe extends Position {

    private final int numPosition; // 1 → 9

    public PositionTicTacToe(int numPosition) {
        this.numPosition = numPosition;
    }

    /**
     * Retourne le numéro de la case
     */
    public int getNumPosition() {
        return numPosition;
    }

    /**
     * Une position est valide si elle est entre 1 et 9
     */
    @Override
    public boolean estValide() {
        return numPosition >= 1 && numPosition <= 9;
    }

    @Override
    public boolean equals(Position autrePos) {
        if (!(autrePos instanceof PositionTicTacToe)) return false;
        PositionTicTacToe p = (PositionTicTacToe) autrePos;
        return this.numPosition == p.numPosition;
    }

    @Override
    public String toString() {
        return "Case = " + numPosition;
    }
}
