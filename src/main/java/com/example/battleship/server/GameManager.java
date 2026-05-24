package com.example.battleship.server;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.logging.Logger;

public final class GameManager {

    private static final Logger LOG = Logger.getLogger(GameManager.class.getName());

    private final BlockingQueue<ClientHandler> waiting = new LinkedBlockingQueue<>();
    private final Object lock = new Object();

    public void register(ClientHandler handler) {
        waiting.offer(handler);
        tryStartSession();
    }

    private void tryStartSession() {
        synchronized (lock) {
            if (waiting.size() < 2) {
                return;
            }

            ClientHandler p1 = waiting.poll();
            ClientHandler p2 = waiting.poll();

            if (p1 != null && p2 != null) {
                GameSession session = new GameSession(p1, p2);

                // Связываем обработчики клиентов с созданной игровой сессией
                p1.setGameSession(session);
                p2.setGameSession(session);

                session.start();
                LOG.info("New GameSession created and started successfully.");
            }
        }
    }
}