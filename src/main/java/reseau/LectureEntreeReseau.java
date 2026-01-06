package reseau;

import moteur.*;

public class LectureEntreeReseau implements LectureEntree {
    private ServeurJeu serveur;
    private ClientJeu client;
    private boolean estServeur;

    public LectureEntreeReseau(ServeurJeu serveur) {
        this.serveur = serveur;
        this.estServeur = true;
    }

    public LectureEntreeReseau(ClientJeu client) {
        this.client = client;
        this.estServeur = false;
    }

    @Override
    public String lireAction(Joueur joueur) {
        try {
            if (estServeur) {
                MessageJeu msg = serveur.recevoir();
                return msg.getAction();
            } else {
                MessageJeu msg = client.recevoir();
                return msg.getAction();
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
