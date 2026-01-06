package puissancequatre;

import moteur.Position;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class PlateauPuissanceQuatreTest {

    private PlateauPuissanceQuatre plateau;

    @BeforeEach
    void setUp() {
        plateau = new PlateauPuissanceQuatre();
    }

    // TEST 1 : Plateau non plein au départ
    @Test
    void testPlateauNonPlein() {
        assertFalse(plateau.estPlein());
    }

    // TEST 2 : Position valide (colonne entre 1 et 7)
    @Test
    void testPositionValide() {
        Position pos = new PositionPuissanceQuatre(0, 3);
        assertTrue(plateau.estPositionValide(pos));
    }

    // TEST 3 : Position invalide
    @Test
    void testPositionInvalide() {
        Position pos = new PositionPuissanceQuatre(0, 8);
        assertFalse(plateau.estPositionValide(pos));
    }

    // TEST 4 : Placer un pion dans une colonne
    @Test
    void testPlacerPion() {
        Position pos = new PositionPuissanceQuatre(0, 1);
        plateau.placerPion(pos, 'X');
        assertTrue(plateau.estColonnePleine(1) == false);
    }

    // TEST 5 : Colonne pleine
    @Test
    void testColonnePleine() {
        for (int i = 0; i < 6; i++) {
            plateau.placerPion(new PositionPuissanceQuatre(0, 1), 'X');
        }
        assertTrue(plateau.estColonnePleine(1));
    }

    // TEST 6 : Victoire verticale
    @Test
    void testVictoireVerticale() {
        for (int i = 0; i < 4; i++) {
            plateau.placerPion(new PositionPuissanceQuatre(0, 1), 'X');
        }

        List<Position> victoire = plateau.verifierVictoire('X');
        assertEquals(4, victoire.size());
    }

    // TEST 7 : Victoire horizontale
    @Test
    void testVictoireHorizontale() {
        for (int col = 1; col <= 4; col++) {
            plateau.placerPion(new PositionPuissanceQuatre(0, col), 'O');
        }

        List<Position> victoire = plateau.verifierVictoire('O');
        assertEquals(4, victoire.size());
    }

    // TEST 8 : Victoire diagonale
    @Test
    void testVictoireDiagonale() {
        // Construction diagonale \
        plateau.placerPion(new PositionPuissanceQuatre(0,1),'X');

        plateau.placerPion(new PositionPuissanceQuatre(0,2),'O');
        plateau.placerPion(new PositionPuissanceQuatre(0,2),'X');

        plateau.placerPion(new PositionPuissanceQuatre(0,3),'O');
        plateau.placerPion(new PositionPuissanceQuatre(0,3),'O');
        plateau.placerPion(new PositionPuissanceQuatre(0,3),'X');

        plateau.placerPion(new PositionPuissanceQuatre(0,4),'O');
        plateau.placerPion(new PositionPuissanceQuatre(0,4),'O');
        plateau.placerPion(new PositionPuissanceQuatre(0,4),'O');
        plateau.placerPion(new PositionPuissanceQuatre(0,4),'X');

        List<Position> victoire = plateau.verifierVictoire('X');
        assertEquals(4, victoire.size());
    }

    // TEST 9 : Deux alignements en même temps
    @Test
    void testVictoireDeuxAlignements() {
        // Vertical colonne 1
        for (int i = 0; i < 4; i++) {
            plateau.placerPion(new PositionPuissanceQuatre(0,1),'X');
        }

        // Horizontal ligne du bas
        for (int col = 2; col <= 5; col++) {
            plateau.placerPion(new PositionPuissanceQuatre(0,col),'X');
        }

        List<Position> victoire = plateau.verifierVictoire('X');
        assertTrue(victoire.size() >= 8,
                "Doit détecter plusieurs alignements gagnants");
    }
}
