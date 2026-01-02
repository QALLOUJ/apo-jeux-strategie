package moteur;

import java.util.List;
public interface Plateau {


    boolean estPositionValide(Position position);


    boolean estVide(Position position);


    void placerPion(Position position, char symboleJoueur);


    boolean estPlein();


    String obtenirRepresentation();
    String obtenirRepresentationApercu(Position position, char symbole);
    String obtenirRepresentationGagnante(List<Position> positionsGagnantes);
}
