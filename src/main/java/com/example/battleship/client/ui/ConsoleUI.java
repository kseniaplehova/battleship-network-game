package com.example.battleship.client.ui;

import com.example.battleship.client.BattleshipClient;
import com.example.battleship.server.protocol.Message;
import com.example.battleship.server.protocol.MessageType;

import java.util.Scanner;

public final class ConsoleUI {

    private final BattleshipClient client = new BattleshipClient();
    private final Scanner scanner = new Scanner(System.in);

    public void start(String host, int port) {

        // === Фаза 1: создаём контроллер ===
        client.prepare();

        // === Регистрируем обработчики событий ===
        client.controller().setOnGameStarted(() -> {
            System.out.println("Игра началась! Ваша роль: " + client.controller().role());
        });

        client.controller().setOnTurnChanged(() -> {
            if (client.controller().isMyTurn()) {
                System.out.println("Ваш ход!");
            } else {
                System.out.println("Ход противника...");
            }
        });

        client.controller().setOnShotResult(result -> {
            System.out.println("Результат вашего выстрела: " + result);
        });

        client.controller().setOnEnemyShot(coord -> {
            System.out.println("Противник стрелял в: " + coord);
        });

        client.controller().setOnGameEnded(result -> {
            System.out.println("Игра окончена: " + result);
        });

        client.controller().setOnErrorOccurred(err -> {
            System.out.println("Ошибка: " + err);
        });

        // === Фаза 2: запускаем сеть ===
        client.connect(host, port);

        // === Основной цикл ввода ===
        while (true) {
            if (client.controller().isMyTurn()) {
                System.out.print("Введите координаты выстрела (например: 3 5): ");
                int x = scanner.nextInt();
                int y = scanner.nextInt();

                client.controller().send(new Message(
                        MessageType.SHOT,
                        x + "," + y
                ));
            }
        }
    }
}
