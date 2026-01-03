package moteur;
import java.util.List;
public interface Affichage {
    void afficherPlateau(Plateau plateau);
    void afficherMessage(String message);
    void afficherGagnant(Joueur joueur, Plateau plateau, List<Position> positionsGagnantes);
    void afficherPartieNulle();
    void afficherTourJoueur(Joueur joueur);
    void afficherApercuCoup(Plateau plateau, Position position, char symbole);
    void afficherMenuPrincipal();
    void afficherErreurChoixInvalide();
    void afficherMessageFin();
}
