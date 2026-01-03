package tictactoe;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class PlateauTicTacToeTest {

    private PlateauTicTacToe plateau;

    @BeforeEach
    void setUp() {
        plateau = new PlateauTicTacToe();
    }

    // TEST 1 : Plateau vide au départ
    @Test
    void testPlateauVide() {
        for (int i = 1; i <= 9; i++) {
            PositionTicTacToe pos = new PositionTicTacToe(i);
            assertTrue(plateau.estVide(pos));
        }
    }

    // TEST 2 : Plateau non plein au départ
    @Test
    void testPlateauNonPlein() {
        assertFalse(plateau.estPlein());
    }

    // TEST 3 : Placer un pion
    @Test
    void testPlacerPion() {
        PositionTicTacToe pos = new PositionTicTacToe(5);
        plateau.placerPion(pos, 'X');
        assertFalse(plateau.estVide(pos));
    }

    // TEST 4 : Position valide
    @Test
    void testPositionValide() {
        PositionTicTacToe pos = new PositionTicTacToe(3);
        assertTrue(plateau.estPositionValide(pos));
    }

    // TEST 5 : Position invalide
    @Test
    void testPositionInvalide() {
        PositionTicTacToe pos = new PositionTicTacToe(10);
        assertFalse(plateau.estPositionValide(pos));
    }

    // TEST 6 : Victoire en ligne
    @Test
    void testVictoireEnLigne() {
        plateau.placerPion(new PositionTicTacToe(1), 'X');
        plateau.placerPion(new PositionTicTacToe(2), 'X');
        plateau.placerPion(new PositionTicTacToe(3), 'X');

        var victoire = plateau.verifierVictoire('X');
        assertEquals(3, victoire.size());
    }

    // TEST 7 : Victoire en colonne
    @Test
    void testVictoireEnColonne() {
        plateau.placerPion(new PositionTicTacToe(1), 'O');
        plateau.placerPion(new PositionTicTacToe(4), 'O');
        plateau.placerPion(new PositionTicTacToe(7), 'O');

        var victoire = plateau.verifierVictoire('O');
        assertEquals(3, victoire.size());
    }

    // TEST 8 : Victoire en diagonale
    @Test
    void testVictoireEnDiagonale() {
        plateau.placerPion(new PositionTicTacToe(1), 'X');
        plateau.placerPion(new PositionTicTacToe(5), 'X');
        plateau.placerPion(new PositionTicTacToe(9), 'X');

        var victoire = plateau.verifierVictoire('X');
        assertEquals(3, victoire.size());
    }

    // TEST 9 : Pas de victoire
    @Test
    void testPasDeVictoire() {
        plateau.placerPion(new PositionTicTacToe(1), 'X');
        plateau.placerPion(new PositionTicTacToe(2), 'X');

        var victoire = plateau.verifierVictoire('X');
        assertEquals(0, victoire.size());
    }

    // TEST 10 : Plateau plein
    @Test
    void testPlateauPlein() {
        char[] pions = {'X','O','X','O','X','O','X','O','X'};
        for (int i = 1; i <= 9; i++) {
            plateau.placerPion(new PositionTicTacToe(i), pions[i-1]);
        }
        assertTrue(plateau.estPlein());
    }

    // TEST 11 : Placer sur une case occupée
    @Test
    void testPlacerSurCaseOccupee() {
        PositionTicTacToe pos = new PositionTicTacToe(5);
        plateau.placerPion(pos, 'X');

        assertThrows(IllegalArgumentException.class, () ->
                plateau.placerPion(pos, 'O')
        );
    }
    // TEST 12 : Victoire avec deux alignements en même temps
    @Test
    void testVictoireDeuxAlignements() {
        // Ligne du haut (1,2,3)
        plateau.placerPion(new PositionTicTacToe(1), 'X');
        plateau.placerPion(new PositionTicTacToe(2), 'X');
        plateau.placerPion(new PositionTicTacToe(3), 'X');

        // Colonne de gauche (1,4,7)
        plateau.placerPion(new PositionTicTacToe(4), 'X');
        plateau.placerPion(new PositionTicTacToe(7), 'X');

        var victoire = plateau.verifierVictoire('X');

        // Deux alignements → au moins 6 positions gagnantes
        assertTrue(victoire.size() >= 6,
                "Devrait détecter deux alignements gagnants en même temps");
    }

}
