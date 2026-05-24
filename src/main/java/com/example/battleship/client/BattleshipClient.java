package com.example.battleship.client;
import com.example.battleship.server.protocol.Message;


import java.util.logging.Logger;

public final class BattleshipClient {

    private static final Logger LOG = Logger.getLogger(BattleshipClient.class.getName());

    private ClientConnection connection;
    private ClientController controller;

    // Фаза 1 — создаём контроллер, но сеть не трогаем
    public void prepare() {
        controller = new ClientController(null); // временно без connection
    }

    // Фаза 2 — запускаем сеть
    // Фаза 2 — запускаем сеть асинхронно
    public void connect(String host, int port) {
        Thread networkThread = new Thread(() -> {
            try {
                ClientConnection conn = new ClientConnection(host, port, msg -> controller.onMessage(msg));
                this.connection = conn;

                // Сначала связываем
                controller.setConnection(conn);

                // Теперь, когда контроллер готов принимать сообщения, запускаем поток чтения!
                conn.startReading();

                LOG.info("Client connected to server");

            } catch (Exception e) {
                LOG.severe("Failed to connect: " + e.getMessage());
                if (controller != null) {
                    controller.onMessage(new Message(com.example.battleship.server.protocol.MessageType.ERROR, "Не удалось подключиться: " + e.getMessage()));
                }
            }
        }, "Battleship-Network-Thread");

        networkThread.setDaemon(true);
        networkThread.start();
    }

    public void stop() {
        if (connection != null) {
            connection.close();
        }
    }

    public ClientController controller() {
        return controller;
    }
}
