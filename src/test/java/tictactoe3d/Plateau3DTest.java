package tictactoe3d;

import moteur.Position;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class Plateau3DTest {

    private Plateau3D plateau;

    @BeforeEach
    void setUp() {
        plateau = new Plateau3D();
    }

    // ===================== POSITIONS =====================

    @Test
    void testPositionValide() {
        assertTrue(plateau.estPositionValide(new Position3D('a', 1)));
        assertTrue(plateau.estPositionValide(new Position3D('c', 9)));
    }

    @Test
    void testPositionInvalide() {
        assertFalse(plateau.estPositionValide(new Position3D('d', 1)));
        assertFalse(plateau.estPositionValide(new Position3D('a', 10)));
    }

    // ===================== CASES VIDES =====================

    @Test
    void testPlateauVideAuDepart() {
        for (char n = 'a'; n <= 'c'; n++) {
            for (int p = 1; p <= 9; p++) {
                assertTrue(plateau.estVide(new Position3D(n, p)));
            }
        }
    }

    // ===================== PLACEMENT =====================

    @Test
    void testPlacerPion() {
        Position3D pos = new Position3D('a', 5);
        plateau.placerPion(pos, 'X');
        assertFalse(plateau.estVide(pos));
    }

    // ===================== PLATEAU PLEIN =====================

    @Test
    void testPlateauNonPleinAuDepart() {
        assertFalse(plateau.estPlein());
    }

    @Test
    void testPlateauPlein() {
        char symbole = 'X';
        for (char n = 'a'; n <= 'c'; n++) {
            for (int p = 1; p <= 9; p++) {
                plateau.placerPion(new Position3D(n, p), symbole);
                symbole = (symbole == 'X') ? 'O' : 'X';
            }
        }
        assertTrue(plateau.estPlein());
    }

    // ===================== VICTOIRES =====================

    @Test
    void testVictoireLigne() {
        plateau.placerPion(new Position3D('a', 1), 'X');
        plateau.placerPion(new Position3D('a', 2), 'X');
        plateau.placerPion(new Position3D('a', 3), 'X');

        List<Position> victoire = plateau.verifierVictoire('X');
        assertEquals(3, victoire.size());
    }

    @Test
    void testVictoireColonne() {
        plateau.placerPion(new Position3D('b', 1), 'O');
        plateau.placerPion(new Position3D('b', 4), 'O');
        plateau.placerPion(new Position3D('b', 7), 'O');

        List<Position> victoire = plateau.verifierVictoire('O');
        assertEquals(3, victoire.size());
    }

    @Test
    void testVictoireProfondeur() {
        plateau.placerPion(new Position3D('a', 5), 'X');
        plateau.placerPion(new Position3D('b', 5), 'X');
        plateau.placerPion(new Position3D('c', 5), 'X');

        List<Position> victoire = plateau.verifierVictoire('X');
        assertEquals(3, victoire.size());
    }

    @Test
    void testVictoireDiagonaleNiveau() {
        plateau.placerPion(new Position3D('a', 1), 'O');
        plateau.placerPion(new Position3D('a', 5), 'O');
        plateau.placerPion(new Position3D('a', 9), 'O');

        List<Position> victoire = plateau.verifierVictoire('O');
        assertEquals(3, victoire.size());
    }

    @Test
    void testVictoireDiagonale3D() {
        plateau.placerPion(new Position3D('a', 1), 'X');
        plateau.placerPion(new Position3D('b', 5), 'X');
        plateau.placerPion(new Position3D('c', 9), 'X');

        List<Position> victoire = plateau.verifierVictoire('X');
        assertEquals(3, victoire.size());
    }

    // ===================== DEUX ALIGNEMENTS =====================

    @Test
    void testDeuxAlignementsEnMemeTemps() {
        // Ligne sur niveau a
        plateau.placerPion(new Position3D('a', 1), 'X');
        plateau.placerPion(new Position3D('a', 2), 'X');
        plateau.placerPion(new Position3D('a', 3), 'X');

        // Profondeur colonne 1
        plateau.placerPion(new Position3D('b', 1), 'X');
        plateau.placerPion(new Position3D('c', 1), 'X');

        List<Position> victoire = plateau.verifierVictoire('X');

        // a1 est commun → 3 + 3 - 1 = 5 positions uniques
        assertTrue(victoire.size() >= 5);
    }

    // ===================== AUCUNE VICTOIRE =====================

    @Test
    void testPasDeVictoire() {
        plateau.placerPion(new Position3D('a', 1), 'X');
        plateau.placerPion(new Position3D('a', 2), 'X');

        List<Position> victoire = plateau.verifierVictoire('X');
        assertEquals(0, victoire.size());
    }

    // ===================== REPRESENTATIONS =====================

    @Test
    void testObtenirRepresentation() {
        String rep = plateau.obtenirRepresentation();
        assertNotNull(rep);
        assertFalse(rep.isEmpty());
    }

    @Test
    void testRepresentationApercu() {
        String rep = plateau.obtenirRepresentationApercu(new Position3D('b', 5), 'X');
        assertNotNull(rep);
    }

    @Test
    void testRepresentationGagnante() {
        plateau.placerPion(new Position3D('a', 1), 'X');
        plateau.placerPion(new Position3D('b', 5), 'X');
        plateau.placerPion(new Position3D('c', 9), 'X');

        List<Position> victoire = plateau.verifierVictoire('X');
        String rep = plateau.obtenirRepresentationGagnante(victoire);

        assertTrue(rep.contains("Positions gagnantes"));
    }
}
