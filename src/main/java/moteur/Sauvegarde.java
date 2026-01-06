package moteur;

import java.io.*;

/**
 * Classe Sauvegarde - Gère la sauvegarde et le chargement des parties de jeu.
 * Supporte plusieurs jeux avec fichiers de sauvegarde distincts.
 */
public class Sauvegarde {
    private static String fichierActuel = null;

    /**
     * Définit le fichier de sauvegarde en fonction du jeu.
     * @param nomJeu Le nom du jeu (exemple: "TicTacToe", "Puissance4")
     */
    public static void definirFichierSauvegarde(String nomJeu) {
        fichierActuel = "savegame_" + nomJeu + ".dat";
    }

    /**
     * Sauvegarde le moteur de jeu dans un fichier.
     * Nettoie les objets transient avant la sérialisation.
     * @param moteur Le moteur de jeu à sauvegarder
     */
    public static void sauvegarder(MoteurDeJeu moteur) {
        if (fichierActuel == null) {
            System.out.println(" Erreur : fichier de sauvegarde non défini !");
            return;
        }

        try {
            // Nettoyer les objets transient avant sauvegarde
            moteur.nettoyerTransient();

            // Sérialiser le moteur dans le fichier
            ObjectOutputStream oos =
                    new ObjectOutputStream(new FileOutputStream(fichierActuel));
            oos.writeObject(moteur);
            oos.close();

            System.out.println(" Partie sauvegardée avec succès !");
        } catch (IOException e) {
            System.out.println(" Erreur sauvegarde : " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Charge le moteur de jeu depuis la sauvegarde.
     * @return Le moteur de jeu chargé, ou null si pas de sauvegarde
     */
    public static MoteurDeJeu charger() {
        if (fichierActuel == null) {
            System.out.println(" Erreur : fichier de sauvegarde non défini !");
            return null;
        }

        if (!sauvegardeExiste()) {
            return null;
        }

        try {
            // Désérialiser le moteur depuis le fichier
            ObjectInputStream ois =
                    new ObjectInputStream(new FileInputStream(fichierActuel));
            MoteurDeJeu moteur = (MoteurDeJeu) ois.readObject();
            ois.close();

            System.out.println(" Partie chargée avec succès !");
            return moteur;
        } catch (IOException | ClassNotFoundException e) {
            System.out.println(" Erreur chargement : " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }

    /**
     * Vérifie si une sauvegarde existe pour le jeu actuel.
     * @return true si le fichier de sauvegarde existe, false sinon
     */
    public static boolean sauvegardeExiste() {
        if (fichierActuel == null) {
            return false;
        }
        return new File(fichierActuel).exists();
    }

    /**
     * Supprime la sauvegarde actuelle.
     * Appelée à la fin d'une session complète.
     */
    public static void supprimerSauvegarde() {
        if (fichierActuel == null) {
            return;
        }

        File file = new File(fichierActuel);
        if (file.exists()) {
            if (file.delete()) {
                System.out.println(" Sauvegarde supprimée");
            } else {
                System.out.println(" Impossible de supprimer la sauvegarde");
            }
        }
    }
}