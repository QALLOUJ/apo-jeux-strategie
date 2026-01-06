package reseau;

import java.io.*;
import java.net.*;

public class ClientJeu {

    private Socket socket;
    private ObjectOutputStream out;
    private ObjectInputStream in;
    private String ip;
    private int port;

    public ClientJeu(String ip, int port) {
        this.ip = ip;
        this.port = port;
    }

    // appelée par Main
    public void seConnecter() {
        try {
            System.out.println(" Connexion au serveur " + ip + ":" + port);
            socket = new Socket(ip, port);

            out = new ObjectOutputStream(socket.getOutputStream());
            in = new ObjectInputStream(socket.getInputStream());

            System.out.println(" Connexion réussie !");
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
