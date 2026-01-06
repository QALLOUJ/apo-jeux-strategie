package terminal;

import moteur.*;
import java.util.List;
import java.util.Scanner;

/**
 * Implémentation de l'interface Affichage pour un affichage dans le terminal.
 */
public class AffichageTerminal implements Affichage {

    private static final int LARGEUR_CADRE = 50;
    private static final String LIGNE_DOUBLE = "════════════════════════════════════════════════";

    private Scanner scanner;

    public AffichageTerminal() {
        this.scanner = new Scanner(System.in);
    }

    // ========== MENUS CENTRALISÉS ==========
    @Override
    public void afficherMenuPrincipal() {
        afficherMessage("╔════════════════════════════════════════╗");
        afficherMessage("║   BIENVENUE AUX JEUX DE SOCIÉTÉ !      ║");
        afficherMessage("╚════════════════════════════════════════╝");
        afficherMessage("");
        afficherMessage("Choisissez un jeu :");
        afficherMessage("1. Tic-Tac-Toe");
        afficherMessage("2. Puissance-Quatre");
        afficherMessage("3. Tic-Tac-Toe 3D");
        afficherMessage("");
    }
    public int afficherMenuJeux() {
        afficherMenuPrincipal();

        System.out.print("Votre choix (1 / 2 / 3) : ");
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            afficherErreurChoixInvalide();
            return -1;
        }
    }
    public int afficherMenuMode() {
        afficherMessage("\nMode de jeu :");
        afficherMessage("1. Joueur vs Joueur");
        afficherMessage("2. Joueur vs IA");
        afficherMessage("3. Joueur à distance");
        afficherMessage("");

        System.out.print("Votre choix (1 ou 2 ou 3) : ");
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            afficherErreurChoixInvalide();
            return -1;
        }
    }
    public String demanderNomJoueur(int numero) {
        System.out.print("Nom du Joueur " + numero + " : ");
        String nom = scanner.nextLine().trim();
        return nom.isEmpty() ? "Joueur " + numero : nom;
    }
    public boolean demanderRepriseSauvegarde() {
        afficherMessage("\n Sauvegarde détectée !");
        System.out.print("Voulez-vous reprendre la partie ? (o/n) : ");
        String rep = scanner.nextLine().trim();
        return rep.equalsIgnoreCase("o");
    }
    public int demanderNbParties() {
        afficherMessage("Voulez-vous enchaîner plusieurs parties ? (Entrée = Oui / autre + Entrée = Non)");
        String reponse = scanner.nextLine();

        if (reponse.isEmpty()) {
            afficherMessage("Combien de parties voulez-vous jouer ?");
            String nbPartiesStr = scanner.nextLine();
            try {
                int nb = Integer.parseInt(nbPartiesStr);
                return nb < 1 ? 1 : nb;
            } catch (NumberFormatException e) {
                return 1;
            }
        }
        return 1;
    }

    // ========== AUTRES MÉTHODES ==========

    @Override
    public void afficherPlateau(Plateau plateau) {
        System.out.println();
        System.out.println("┌" + "─".repeat(LARGEUR_CADRE - 2) + "┐");
        System.out.println("│" + centrer("PLATEAU DE JEU", LARGEUR_CADRE - 2) + "│");
        System.out.println("└" + "─".repeat(LARGEUR_CADRE - 2) + "┘");
        System.out.println();
        System.out.println(plateau.obtenirRepresentation());
        System.out.println();
    }

    @Override
    public void afficherMessage(String message) {
        System.out.println(message);
    }

    @Override
    public void afficherGagnant(Joueur joueur, Plateau plateau, List<Position> positionsGagnantes) {
        System.out.println();
        System.out.println("╔" + LIGNE_DOUBLE + "╗");
        System.out.println("║" + centrer("", LARGEUR_CADRE - 2) + "║");
        System.out.println("║" + centrer("🎉  VICTOIRE !  🎉", LARGEUR_CADRE - 2) + "║");
        System.out.println("║" + centrer("", LARGEUR_CADRE - 2) + "║");
        System.out.println("╠" + LIGNE_DOUBLE + "╣");

        String messageGagnant = "Le joueur " + joueur.getNom() +
                " (" + joueur.getSymbole() + ") a gagné !";
        System.out.println("║" + centrer("", LARGEUR_CADRE - 2) + "║");
        System.out.println("║" + centrer(messageGagnant, LARGEUR_CADRE - 2) + "║");
        System.out.println("║" + centrer("", LARGEUR_CADRE - 2) + "║");

        System.out.println("╚" + LIGNE_DOUBLE + "╝");
        System.out.println();

        System.out.println("Configuration finale :");
        System.out.println();
        String representation = plateau.obtenirRepresentationGagnante(positionsGagnantes);
        System.out.println(representation);
        System.out.println();

        System.out.println("🏆 Félicitations " + joueur.getNom() + " ! 🏆");
        System.out.println();
    }

    @Override
    public void afficherPartieNulle() {
        System.out.println();
        System.out.println("╔" + LIGNE_DOUBLE + "╗");
        System.out.println("║" + centrer("", LARGEUR_CADRE - 2) + "║");
        System.out.println("║" + centrer("⚖️  MATCH NUL !  ⚖️", LARGEUR_CADRE - 2) + "║");
        System.out.println("║" + centrer("", LARGEUR_CADRE - 2) + "║");
        System.out.println("╠" + LIGNE_DOUBLE + "╣");

        System.out.println("║" + centrer("", LARGEUR_CADRE - 2) + "║");
        System.out.println("║" + centrer("Aucun joueur n'a gagné.", LARGEUR_CADRE - 2) + "║");
        System.out.println("║" + centrer("Le plateau est plein !", LARGEUR_CADRE - 2) + "║");
        System.out.println("║" + centrer("", LARGEUR_CADRE - 2) + "║");

        System.out.println("╚" + LIGNE_DOUBLE + "╝");
        System.out.println();

        System.out.println("🤝 Bien joué à tous les deux ! 🤝");
        System.out.println();
    }

    @Override
    public void afficherTourJoueur(Joueur joueur) {
        System.out.println();
        System.out.println("╔" + LIGNE_DOUBLE + "╗");
        System.out.println("║" + centrer("TOUR DU JOUEUR", LARGEUR_CADRE - 2) + "║");
        System.out.println("╠" + LIGNE_DOUBLE + "╣");
        String infoJoueur = "➤  " + joueur.getNom() + " (" + joueur.getSymbole() + ")";
        System.out.println("║" + centrer(infoJoueur, LARGEUR_CADRE - 3) + "║");
        System.out.println("╚" + LIGNE_DOUBLE + "╝");
        System.out.println();
    }

    @Override
    public void afficherApercuCoup(Plateau plateau, Position position, char symbole) {
        System.out.println();
        System.out.println(" Aperçu du coup proposé :");
        System.out.println("┌" + "─".repeat(LARGEUR_CADRE - 2) + "┐");
        System.out.println("│" + centrer("PLATEAU DE JEU", LARGEUR_CADRE - 2) + "│");
        System.out.println("└" + "─".repeat(LARGEUR_CADRE - 2) + "┘");
        System.out.println();
        System.out.println(plateau.obtenirRepresentationApercu(position, symbole));
        System.out.println();
    }

    public void afficherVainqueurSession(Joueur joueur1, int score1, Joueur joueur2, int score2) {
        System.out.println();
        System.out.println("╔════════════════════════════════════════╗");
        System.out.println("║        VAINQUEUR DE LA SESSION !       ║");
        System.out.println("╚════════════════════════════════════════╝");
        System.out.println();

        if (score1 > score2) {
            System.out.println("🏆 " + joueur1.getNom() + " remporte la session ! 🏆");
        } else if (score2 > score1) {
            System.out.println("🏆 " + joueur2.getNom() + " remporte la session ! 🏆");
        } else {
            System.out.println("🤝 Session terminée sur une égalité parfaite ! 🤝");
        }

        System.out.println();
        System.out.println("=== SCORE FINAL ===");
        System.out.println(joueur1.getNom() + " : " + score1 + " points");
        System.out.println(joueur2.getNom() + " : " + score2 + " points");
        System.out.println();
    }

    public void afficherMessageFin() {
        afficherMessage("");
        afficherMessage("Merci d'avoir joué ! À bientôt !");
    }

    public void afficherErreurChoixInvalide() {
        afficherMessage("❌ Choix invalide ! Veuillez entrer un nombre valide.");
    }

    private String centrer(String texte, int largeur) {
        if (texte.length() >= largeur) {
            return texte.substring(0, largeur);
        }

        int espacesTotal = largeur - texte.length();
        int espacesGauche = espacesTotal / 2;
        int espacesDroite = espacesTotal - espacesGauche;

        return " ".repeat(espacesGauche) + texte + " ".repeat(espacesDroite);
    }

    public void fermer() {
        if (scanner != null) {
            scanner.close();
        }
    }
    public int afficherMenuReseau() {
        afficherMessage("");
        afficherMessage("Mode réseau sélectionné.");
        afficherMessage("1. Héberger une partie");
        afficherMessage("2. Rejoindre une partie");
        System.out.print("Votre choix : ");

        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            afficherErreurChoixInvalide();
            return -1;
        }
    }

}