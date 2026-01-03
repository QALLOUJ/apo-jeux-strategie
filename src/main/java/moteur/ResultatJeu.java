package moteur;
public enum ResultatJeu {

    /**
     * La partie est toujours en cours.
     */
    EN_COURS("La partie continue"),

    /**
     * Un des joueurs a remporté la partie.
     */
    VICTOIRE("Un joueur a remporté la partie"),

    /**
     * La partie se termine sans gagnant.
     */
    NUL("La partie est nulle");

    // ---- Attribut ----
    private final String description;

    /**
     * Constructeur interne de l'énumération.
     *
     * @param description Texte descriptif associé au résultat
     */
    ResultatJeu(String description) {
        this.description = description;
    }

    /**
     * Retourne la description textuelle du résultat.
     *
     * @return description associée au résultat
     */
    public String getDescription() {
        return description;
    }

    /**

     *
     * @return true si le résultat correspond à une fin de partie,
     *         false si la partie est encore en cours
     */
    public boolean estTerminee() {
        return this != EN_COURS;
    }
}
