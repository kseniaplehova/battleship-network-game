package com.example.battleship.client;

import com.example.battleship.server.protocol.Message;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.function.Consumer;

public final class ClientController {

    private static final Logger logger = LogManager.getLogger(ClientController.class);

    private ClientConnection connection;

    private Runnable onGameStarted;
    private Runnable onTurnChanged;
    private Consumer<String> onShotResult;
    private Consumer<String> onEnemyShot;
    private Consumer<String> onGameEnded;
    private Consumer<String> onErrorOccurred;

    private boolean myTurn = false;
    private String role;

    public ClientController(ClientConnection connection) {
        this.connection = connection;
    }

    public void setConnection(ClientConnection connection) {
        this.connection = connection;
    }

    public void send(Message msg) {
        if (connection != null) {
            connection.send(msg);
        } else {
            logger.warn("Попытка отправить сообщение при отсутствии активного соединения: {}", msg);
        }
    }

    public void onMessage(Message msg) {
        logger.info("Контроллер обрабатывает событие [{}] с данными: '{}'", msg.type(), msg.payload());

        switch (msg.type()) {
            case GAME_START -> {
                role = msg.payload();
                if (onGameStarted != null) onGameStarted.run();
            }
            case TURN -> {
                myTurn = msg.payload().equals("YOU");
                if (onTurnChanged != null) onTurnChanged.run();
            }
            case SHOT_RESULT -> {
                if (onShotResult != null) onShotResult.accept(msg.payload());
            }
            case ENEMY_SHOT -> {
                if (onEnemyShot != null) onEnemyShot.accept(msg.payload());
            }
            case GAME_END -> {
                if (onGameEnded != null) onGameEnded.accept(msg.payload());
            }
            case ERROR -> {
                if (onErrorOccurred != null) onErrorOccurred.accept(msg.payload());
            }
        }
    }

    public boolean isMyTurn() { return myTurn; }
    public String role() { return role; }

    public void setOnGameStarted(Runnable r) { this.onGameStarted = r; }
    public void setOnTurnChanged(Runnable r) { this.onTurnChanged = r; }
    public void setOnShotResult(Consumer<String> c) { this.onShotResult = c; }
    public void setOnEnemyShot(Consumer<String> c) { this.onEnemyShot = c; }
    public void setOnGameEnded(Consumer<String> c) { this.onGameEnded = c; }
    public void setOnErrorOccurred(Consumer<String> c) { this.onErrorOccurred = c; }

    public void onError(String errorMessage) {
        logger.error("Внутренняя ошибка контроллера: {}", errorMessage);
        if (onErrorOccurred != null) {
            onErrorOccurred.accept(errorMessage);
        }
    }
}