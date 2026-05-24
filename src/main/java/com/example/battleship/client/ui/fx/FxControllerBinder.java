package com.example.battleship.client.ui.fx;

import com.example.battleship.client.ClientController;
import com.example.battleship.server.protocol.Message;
import com.example.battleship.server.protocol.MessageType;
import javafx.application.Platform;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public final class FxControllerBinder {

    private static final Logger logger = LogManager.getLogger(FxControllerBinder.class);

    public FxControllerBinder(ClientController controller, GameView view) {

        // === Взаимодействие UI → Контроллер ===
        view.enemyGrid().setOnCellClick((x, y) -> {
            if (controller.isMyTurn()) {
                logger.info("Игрок инициировал клик по клетке ({}, {}) поля противника", x, y);
                view.setEnemyBoardInteractive(false);
                controller.send(new Message(MessageType.SHOT, x + "," + y));
            }
        });

        // === Контроллер → UI ===

        controller.setOnGameStarted(() ->
                Platform.runLater(() -> {
                    logger.info("UI получил событие начала игры. Моя роль: {}", controller.role());
                    view.status().setText("Игра началась. Ваша роль: " + controller.role());
                    view.setEnemyBoardInteractive(controller.isMyTurn());
                })
        );

        controller.setOnTurnChanged(() ->
                Platform.runLater(() -> {
                    boolean myTurn = controller.isMyTurn();
                    logger.info("UI обновляет состояние хода. Мой ход: {}", myTurn);
                    if (myTurn) {
                        view.status().setText("Ваш ход. Выберите клетку на поле противника.");
                        view.setEnemyBoardInteractive(true);
                    } else {
                        view.status().setText("Ход соперника. Ожидайте...");
                        view.setEnemyBoardInteractive(false);
                    }
                })
        );

        controller.setOnShotResult(payload ->
                Platform.runLater(() -> {
                    try {
                        logger.debug("UI обрабатывает результат выстрела: {}", payload);
                        String[] parts = payload.split(":");
                        String[] xy = parts[0].split(",");
                        int x = Integer.parseInt(xy[0].trim());
                        int y = Integer.parseInt(xy[1].trim());
                        String result = parts[1].trim();

                        switch (result) {
                            case "HIT" -> {
                                view.enemyGrid().markHit(x, y);
                                view.setEnemyBoardInteractive(true);
                            }
                            case "SUNK" -> {
                                view.enemyGrid().markSunk(x, y);
                                view.setEnemyBoardInteractive(true);
                            }
                            case "MISS" -> {
                                view.enemyGrid().markMiss(x, y);
                                view.setEnemyBoardInteractive(false);
                            }
                        }
                    } catch (Exception e) {
                        logger.error("Ошибка UI при парсинге SHOT_RESULT: {}", payload, e);
                    }
                })
        );

        controller.setOnEnemyShot(payload ->
                Platform.runLater(() -> {
                    try {
                        logger.debug("UI отображает вражеский выстрел: {}", payload);
                        String[] parts = payload.split(":");
                        String[] xy = parts[0].split(",");
                        int x = Integer.parseInt(xy[0].trim());
                        int y = Integer.parseInt(xy[1].trim());
                        String result = parts[1].trim();

                        switch (result) {
                            case "HIT" -> view.myGrid().markHit(x, y);
                            case "SUNK" -> view.myGrid().markSunk(x, y);
                            case "MISS" -> view.myGrid().markMiss(x, y);
                        }
                    } catch (Exception e) {
                        logger.error("Ошибка UI при парсинге ENEMY_SHOT: {}", payload, e);
                    }
                })
        );

        controller.setOnGameEnded(payload ->
                Platform.runLater(() -> {
                    logger.info("UI зафиксировал окончание игры: {}", payload);
                    view.status().setText("Игра окончена: " + payload);
                    view.setEnemyBoardInteractive(false);
                })
        );

        controller.setOnErrorOccurred(payload ->
                Platform.runLater(() -> {
                    logger.error("UI вывел сообщение об ошибке: {}", payload);
                    view.status().setText("Ошибка: " + payload);
                })
        );
    }
}