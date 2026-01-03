package tictactoe;

import moteur.*;
import terminal.LectureEntreeTerminal;
import terminal.AffichageTerminal;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class MoteurTicTacToeTest {

    private MoteurTicTacToe moteur;

    @BeforeEach
    void setUp() {
        LectureEntreeTerminal lecture = new LectureEntreeTerminal();
        AffichageTerminal affichage = new AffichageTerminal();

        Joueur j1 = new JoueurHumain("Chafae", 'X', lecture);
        Joueur j2 = new JoueurHumain("Ashley", 'O', lecture);

        moteur = new MoteurTicTacToe(j1, j2, affichage, lecture);
        moteur.initialiserEtatJeu();
    }

    // Action valide
    @Test
    void testActionValide() {
        assertTrue(moteur.estActionValide("5"));
    }

    // Action hors limites
    @Test
    void testActionInvalideHorsBornes() {
        assertFalse(moteur.estActionValide("10"));
        assertFalse(moteur.estActionValide("0"));
    }

    // Action non numérique
    @Test
    void testActionInvalideNonNumerique() {
        assertFalse(moteur.estActionValide("abc"));
    }

    // Analyse action
    @Test
    void testAnalyserAction() {
        Position pos = moteur.analyserAction("3");
        assertNotNull(pos);
        assertTrue(pos instanceof PositionTicTacToe);
    }
}
