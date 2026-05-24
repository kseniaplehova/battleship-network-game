package com.example.battleship.server;

import com.example.battleship.server.protocol.Message;
import com.example.battleship.server.protocol.MessageType;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.nio.charset.StandardCharsets;

public final class ClientHandler implements Runnable {
    private static final Logger logger = LogManager.getLogger(ClientHandler.class);

    private final Socket socket;
    private final BufferedReader in;
    private final PrintWriter out;

    private GameSession gameSession;
    private volatile boolean isRunning = true;

    public ClientHandler(Socket socket) throws IOException {
        this.socket = socket;
        this.in = new BufferedReader(new InputStreamReader(socket.getInputStream(), StandardCharsets.UTF_8));
        this.out = new PrintWriter(socket.getOutputStream(), true, StandardCharsets.UTF_8);
    }

    public void setGameSession(GameSession gameSession) {
        this.gameSession = gameSession;
    }

    @Override
    public void run() {
        try {
            String rawLine;
            while (isRunning && (rawLine = in.readLine()) != null) {
                logger.debug("Получена сырая строка: {}", rawLine);

                try {
                    Message message = parseMessage(rawLine);
                    if (gameSession != null) {
                        gameSession.handleMessage(this, message);
                    } else {
                        send(new Message(MessageType.ERROR, "Ожидание второго игрока..."));
                    }
                } catch (IllegalArgumentException e) {
                    logger.warn("Неверный формат сообщения от клиента: {}", rawLine);
                    send(new Message(MessageType.ERROR, "Неподдерживаемый протокол"));
                }
            }
        } catch (IOException e) {
            logger.info("Соединение потеряно или закрыто для сокета: {}", socket.getRemoteSocketAddress());
        } finally {
            closeConnection();
        }
    }

    /**
     * Безопасная отправка сообщения клиенту с использованием разделителя ':'
     */
    public synchronized void send(Message message) {
        if (!isRunning) return;

        String type = message.type().name();
        String payload = message.payload();
        String serialized = (payload == null || payload.isEmpty()) ? type : type + ":" + payload;

        out.println(serialized);
    }

    /**
     * Парсинг строки в объект Message по разделителю ':'
     */
    private Message parseMessage(String line) {
        String[] parts = line.split(":", 2);
        MessageType type = MessageType.valueOf(parts[0].trim());
        String payload = parts.length > 1 ? parts[1].trim() : "";
        return new Message(type, payload);
    }

    public void closeConnection() {
        if (!isRunning) return;
        isRunning = false;

        logger.info("Закрытие ресурсов для клиента.");
        if (gameSession != null) {
            gameSession.finish(this, "disconnect");
        }

        try {
            if (!socket.isClosed()) {
                socket.close();
            }
        } catch (IOException e) {
            logger.error("Ошибка при закрытии сокета: ", e);
        }
    }
}