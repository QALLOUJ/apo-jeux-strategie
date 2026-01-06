package reseau;

import java.io.*;
import java.net.*;

public class ServeurJeu {

    private ServerSocket serverSocket;
    private Socket client;
    private ObjectOutputStream out;
    private ObjectInputStream in;
    private int port;

    public ServeurJeu(int port) {
        this.port = port;
    }

    // appelée par Main
    public void demarrer() {
        try {
            serverSocket = new ServerSocket(port);
            System.out.println(" Serveur démarré sur le port " + port);
        } catch (IOException e) {
            throw new RuntimeException("Erreur démarrage serveur", e);
        }
    }

    // appelée par Main
    public void attendreConnexion() {
        try {
            System.out.println(" En attente d’un client...");
            client = serverSocket.accept();
            System.out.println(" Client connecté !");

            out = new ObjectOutputStream(client.getOutputStream());
            in = new ObjectInputStream(client.getInputStream());
        } catch (IOException e) {
            throw new RuntimeException("Erreur connexion client", e);
        }
    }

    public void envoyer(MessageJeu msg) throws IOException {
        out.writeObject(msg);
        out.flush();
    }

    public MessageJeu recevoir() throws IOException, ClassNotFoundException {
        return (MessageJeu) in.readObject();
    }
}
