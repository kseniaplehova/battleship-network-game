package com.example.battleship.client.ui.fx;

import com.example.battleship.client.BattleshipClient;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public final class BattleshipApp extends Application {

    private BattleshipClient client;

    @Override
    public void start(Stage stage) {

        // 1. Создаём клиент, но сеть НЕ запускаем
        client = new BattleshipClient();
        client.prepare(); // контроллер создан, но сокет не открыт

        // 2. Создаём UI
        GameView view = new GameView();

        // 3. Связываем контроллер и UI
        new FxControllerBinder(client.controller(), view);

        // 4. Теперь безопасно запускаем сеть
        client.connect("localhost", 5555);

        // 5. Настраиваем окно
        stage.setTitle("Battleship — JavaFX");
        stage.setScene(new Scene(view.root(), 900, 600));
        stage.setResizable(false);

        // 6. Корректное завершение
        stage.setOnCloseRequest(e -> client.stop());

        stage.show();
    }

    @Override
    public void stop() {
        if (client != null) {
            client.stop();
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
