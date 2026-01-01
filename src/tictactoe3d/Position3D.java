package tictactoe3d;

import moteur.Position;
import java.io.Serializable;

/**
 * Représente une position dans le tic-tac-toe 3D.
 * Format : niveau (a, b, c) + position (1-9)
 * Exemple : a1, b5, c9
 */
public class Position3D extends Position implements Serializable {

    private static final long serialVersionUID = 1L;
    private final char niveau;
    private final int position;

    public Position3D(char niveau, int position) {
        this.niveau = niveau;
        this.position = position;
    }

    public char getNiveau() {
        return niveau;
    }

    public int getPosition() {
        return position;
    }

    public int getLigne() {
        return (position - 1) / 3;
    }

    public int getColonne() {
        return (position - 1) % 3;
    }

    public int getNiveauIndex() {
        return niveau - 'a';
    }

    @Override
    public boolean estValide() {
        return (niveau >= 'a' && niveau <= 'c') &&
                (position >= 1 && position <= 9);
    }

    @Override
    public String toString() {
        return "" + niveau + position;
    }

    @Override
    public boolean equals(Object obj) {
        if (!(obj instanceof Position3D)) return false;
        Position3D other = (Position3D) obj;
        return this.niveau == other.niveau &&
                this.position == other.position;
    }

    @Override
    public int hashCode() {
        return (niveau + ":" + position).hashCode();
    }

    @Override
    public boolean equals(moteur.Position p) {
        if (!(p instanceof Position3D)) return false;
        Position3D other = (Position3D) p;
        return this.niveau == other.niveau && this.position == other.position;
    }
}