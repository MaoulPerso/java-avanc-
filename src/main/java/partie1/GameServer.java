package partie1;

public class GameServer {
 private final int port;
 private int connectedPlayers = 0;

    // 1. Implémente le pattern Singleton avec Double-Checked Locking. (3 pts)
    private static volatile GameServer srv = null;
    
    public static GameServer getInstance() {
        if (srv == null) {
            synchronized (GameServer.class) {
                if (srv == null) { 
                    srv = new GameServer();
                }
            }
        } 
        return srv;
    }

    // Le port est fixé à 8080 à la création.
    private GameServer() {
        System.out.println("Init serveur...");
        this.port = 8080;
    }

    // 2. Méthode connect() : incrémente connectedPlayers. (1 pt)
    public void connect() {
        this.connectedPlayers = this.connectedPlayers + 1;
    }

    // 3. Méthode getConnectedPlayers() : retourne le nombre de joueurs. (1 pt)
    public int getConnectedPlayers() { 
        return this.connectedPlayers; 
    }
}
