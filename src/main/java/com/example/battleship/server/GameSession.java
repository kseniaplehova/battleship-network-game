package com.example.battleship.server;

import com.example.battleship.model.Board;
import com.example.battleship.model.Ship;
import com.example.battleship.model.ShipType;
import com.example.battleship.model.ShotResult;
import com.example.battleship.server.protocol.Message;
import com.example.battleship.server.protocol.MessageType;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.Random;

public final class GameSession {
    private static final Logger logger = LogManager.getLogger(GameSession.class);

    private final ClientHandler p1;
    private final ClientHandler p2;

    // Реальные доски игроков с кораблями
    private final Board p1Board;
    private final Board p2Board;

    private volatile ClientHandler currentTurnPlayer;
    private volatile boolean isFinished = false;

    public GameSession(ClientHandler p1, ClientHandler p2) {
        this.p1 = p1;
        this.p2 = p2;
        this.p1Board = new Board();
        this.p2Board = new Board();

        // Автоматически расставляем корабли для обоих игроков при создании сессии
        generateRandomFleet(p1Board);
        generateRandomFleet(p2Board);
    }

    public void start() {
        logger.info("Старт игровой сессии. Корабли успешно сгенерированы.");

        p1.send(new Message(MessageType.GAME_START, "PLAYER1"));
        p2.send(new Message(MessageType.GAME_START, "PLAYER2"));

        currentTurnPlayer = p1;

        p1.send(new Message(MessageType.TURN, "YOU"));
        p2.send(new Message(MessageType.TURN, "ENEMY"));
    }

    public void handleMessage(ClientHandler from, Message msg) {
        if (isFinished) return;

        if (msg.type() == MessageType.SHOT) {
            if (from != currentTurnPlayer) {
                from.send(new Message(MessageType.ERROR, "Сейчас не ваш ход!"));
                return;
            }

            ClientHandler enemy = (from == p1 ? p2 : p1);
            Board enemyBoard = (from == p1 ? p2Board : p1Board);

            String coordinates = msg.payload(); // "x,y"

            try {
                String[] xy = coordinates.split(",");
                int x = Integer.parseInt(xy[0].trim());
                int y = Integer.parseInt(xy[1].trim());

                // Выполняем реальный выстрел по доске противника
                ShotResult shotResult = enemyBoard.shoot(x, y);

                if (shotResult == ShotResult.ALREADY) {
                    from.send(new Message(MessageType.ERROR, "Вы уже стреляли в эту клетку!"));
                    // Возвращаем право хода, чтобы разблокировать UI
                    from.send(new Message(MessageType.TURN, "YOU"));
                    return;
                }

                // Переводим результат во внутренний протокол ("HIT", "MISS", "SUNK")
                String resultProtocol = "MISS";
                if (shotResult == ShotResult.HIT) resultProtocol = "HIT";
                if (shotResult == ShotResult.KILL) resultProtocol = "SUNK";

                // Отправляем исходы обоим участникам
                from.send(new Message(MessageType.SHOT_RESULT, coordinates + ":" + resultProtocol));
                enemy.send(new Message(MessageType.ENEMY_SHOT, coordinates + ":" + resultProtocol));

                // Проверяем, завершилась ли игра
                if (enemyBoard.allShipsSunk()) {
                    finish(from, "Победа! Вы уничтожили все корабли соперника.");
                    return;
                }

                // Передача хода по правилам: при промахе ход меняется, при попадании — остаётся
                if (shotResult == ShotResult.MISS) {
                    switchTurn();
                } else {
                    from.send(new Message(MessageType.TURN, "YOU"));
                    enemy.send(new Message(MessageType.TURN, "ENEMY"));
                }

            } catch (Exception e) {
                logger.error("Ошибка при обработке координат выстрела: {}", coordinates, e);
                from.send(new Message(MessageType.ERROR, "Некорректные координаты выстрела"));
                from.send(new Message(MessageType.TURN, "YOU"));
            }
        }
    }

    private void switchTurn() {
        currentTurnPlayer = (currentTurnPlayer == p1 ? p2 : p1);

        if (currentTurnPlayer == p1) {
            p1.send(new Message(MessageType.TURN, "YOU"));
            p2.send(new Message(MessageType.TURN, "ENEMY"));
        } else {
            p2.send(new Message(MessageType.TURN, "YOU"));
            p1.send(new Message(MessageType.TURN, "ENEMY"));
        }
    }

    public synchronized void finish(ClientHandler who, String reason) {
        if (isFinished) return;
        isFinished = true;

        ClientHandler enemy = (who == p1 ? p2 : p1);

        if ("disconnect".equals(reason)) {
            enemy.send(new Message(MessageType.GAME_END, "Соперник отключился от игры. Победа присуждена вам!"));
        } else {
            // who — это тот, кто выиграл
            who.send(new Message(MessageType.GAME_END, "Вы победили! Поздравляем!"));
            enemy.send(new Message(MessageType.GAME_END, "Вы проиграли. Все ваши корабли потоплены."));
        }
    }

    /**
     * Вспомогательный метод для автоматической расстановки классического флота:
     * 1 четырехпалубный, 2 трехпалубных, 3 двухпалубных, 4 однопалубных.
     */
    private void generateRandomFleet(Board board) {
        Random random = new Random();
        ShipType[] fleetTypes = {
                ShipType.FOUR_DECK,
                ShipType.THREE_DECK, ShipType.THREE_DECK,
                ShipType.TWO_DECK, ShipType.TWO_DECK, ShipType.TWO_DECK,
                ShipType.ONE_DECK, ShipType.ONE_DECK, ShipType.ONE_DECK, ShipType.ONE_DECK
        };

        for (ShipType type : fleetTypes) {
            boolean placed = false;
            int attempts = 0;
            while (!placed && attempts < 500) {
                attempts++;
                int startX = random.nextInt(10);
                int startY = random.nextInt(10);
                boolean isHorizontal = random.nextBoolean();

                int endX = startX + (isHorizontal ? type.length() - 1 : 0);
                int endY = startY + (isHorizontal ? 0 : type.length() - 1);

                if (endX < 10 && endY < 10) {
                    try {
                        Ship ship = new Ship(type, startX, startY, endX, endY);
                        board.placeShip(ship);
                        placed = true;
                    } catch (IllegalArgumentException e) {
                        // Попали на чужой корабль или в зону окружения — пробуем еще раз
                    }
                }
            }
        }
    }
}