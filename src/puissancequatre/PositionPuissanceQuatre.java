package puissancequatre;
import moteur.Position;
public class PositionPuissanceQuatre extends Position {
    private static final long serialVersionUID = 1L;

    private final int ligne;    // 0..5
    private final int colonne;  // 0..6

    public PositionPuissanceQuatre(int ligne, int colonne) {
        this.ligne = ligne;
        this.colonne = colonne;
    }

    public int getLigne() {
        return ligne;
    }

    public int getColonne() {
        return colonne;
    }

    @Override
    public boolean estValide() {
        return ligne >= 0 && ligne < 6 && colonne >= 0 && colonne < 7;
    }

    @Override
    public String toString() {
        // Conversion UNIQUEMENT pour affichage
        return "(ligne=" + (ligne + 1) + ", colonne=" + (colonne + 1) + ")";
    }
}
