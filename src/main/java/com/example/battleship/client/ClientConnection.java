package com.example.battleship.client;

import com.example.battleship.server.protocol.Message;
import com.example.battleship.server.protocol.ProtocolCodec;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.util.function.Consumer;

public final class ClientConnection {

    private static final Logger logger = LogManager.getLogger(ClientConnection.class);

    private final Socket socket;
    private final PrintWriter out;
    private final Consumer<Message> onMessage;

    public ClientConnection(String host, int port, Consumer<Message> onMessage) throws IOException {
        logger.info("Попытка установить соединение с сервером {}:{}", host, port);
        this.socket = new Socket(host, port);
        this.out = new PrintWriter(socket.getOutputStream(), true, StandardCharsets.UTF_8);
        this.onMessage = onMessage;
        logger.info("Соединение успешно установлено");
    }

    public void startReading() {
        Thread reader = new Thread(() -> {
            logger.info("Запущен фоновый поток чтения сетевых пакетов");
            try (BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream(), StandardCharsets.UTF_8))) {
                String line;
                while ((line = in.readLine()) != null) {
                    logger.debug("Получена сырая строка от сервера: {}", line);
                    try {
                        Message msg = ProtocolCodec.decode(line);
                        onMessage.accept(msg);
                    } catch (Exception e) {
                        logger.error("Ошибка декодирования входящего сообщения '{}': {}", line, e.getMessage());
                    }
                }
            } catch (IOException e) {
                logger.warn("Соединение с сервером разорвано: {}", e.getMessage());
            } finally {
                close();
            }
        });

        reader.setDaemon(true);
        reader.start();
    }

    public void send(Message msg) {
        try {
            String encoded = ProtocolCodec.encode(msg);
            logger.debug("Отправка сообщения серверу: {}", encoded);
            out.println(encoded);
        } catch (Exception e) {
            logger.error("Критическая ошибка при отправке сообщения: {}", msg, e);
        }
    }

    public void close() {
        logger.info("Закрытие сетевых ресурсов клиента...");
        try {
            out.close();
            if (!socket.isClosed()) {
                socket.close();
            }
            logger.info("Сетевые ресурсы успешно очищены");
        } catch (IOException e) {
            logger.error("Ошибка при закрытии сокета клиента", e);
        }
    }
}