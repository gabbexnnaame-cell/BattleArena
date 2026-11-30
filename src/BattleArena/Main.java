package BattleArena;

import javax.swing.SwingUtilities;
import Networking.Server;

public class Main {

  public static void main(String[] args) {
    Thread serverThread = new Thread(() -> {
      Server server = new Server();
      server.startServer();
    });

    serverThread.setDaemon(true);
    serverThread.start();


    SwingUtilities.invokeLater(() -> {
      new Frame();
    });
  }
}