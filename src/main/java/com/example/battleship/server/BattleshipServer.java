package com.example.battleship.server;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * 9. Игра по сети в «Морской бой».
 */

public final class BattleshipServer {
    private static final Logger logger = LogManager.getLogger(BattleshipServer.class);
    private static final int PORT = 5555;

    public static void main(String[] args) {
        logger.info("Запуск сервера Морского Боя...");

        GameManager gameManager = new GameManager();

        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            logger.info("Сервер успешно запущен на порту {}", PORT);

            while (!serverSocket.isClosed()) {
                logger.info("Ожидание нового подключения...");
                Socket socket = serverSocket.accept();
                logger.info("Клиент подключился из {}", socket.getRemoteSocketAddress());

                try {
                    ClientHandler handler = new ClientHandler(socket);

                    gameManager.register(handler);

                    Thread clientThread = new Thread(handler, "ClientHandler-" + socket.getPort());
                    clientThread.start();

                } catch (IOException ex) {
                    logger.error("Ошибка при создании обработчика клиента: ", ex);
                }
            }
        } catch (IOException e) {
            logger.error("Критическая ошибка в работе ServerSocket: ", e);
        }
    }
}