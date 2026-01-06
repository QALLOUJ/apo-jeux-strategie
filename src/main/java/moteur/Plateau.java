package moteur;

import java.util.List;
public interface Plateau {

    //Vérifie si la position donnée est valide sur le plateau
    boolean estPositionValide(Position position);

    //Vérifie si la case à cette position est vide
    boolean estVide(Position position);

    // Place un pion (symbole du joueur) à la position donnee
    void placerPion(Position position, char symboleJoueur);

    //Indique si le plateau est complètement rempli
    boolean estPlein();

    //Retourne la représentation textuelle du plateau
    String obtenirRepresentation();
    //Retourne une représentation avec un aperçu du coup à jouer
    String obtenirRepresentationApercu(Position position, char symbole);
    //Retourne une représentation mettant en valeur les positions gagnantes
    String obtenirRepresentationGagnante(List<Position> positionsGagnantes);
}
