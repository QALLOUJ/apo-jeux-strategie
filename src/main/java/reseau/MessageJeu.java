package reseau;

import java.io.Serializable;

public class MessageJeu implements Serializable {
    private String action;   // ex: "5"
    private String type;     // ACTION, ETAT, FIN

    public MessageJeu(String type, String action) {
        this.type = type;
        this.action = action;
    }

    public String getType() {
        return type;
    }

    public String getAction() {
        return action;
    }
}
