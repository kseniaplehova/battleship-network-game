package com.example.battleship.client.ui.fx;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

public final class GameView {

    private final BorderPane root = new BorderPane();
    private final Label statusLabel = new Label("Подключение к серверу...");

    private final GridView myGrid = new GridView();
    private final GridView enemyGrid = new GridView();

    public GameView() {
        buildUi();
    }

    private void buildUi() {
        root.setPadding(new Insets(20));

        // 1. Настройка верхней панели статуса
        statusLabel.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        HBox statusContainer = new HBox(statusLabel);
        statusContainer.setAlignment(Pos.CENTER);
        statusContainer.setPadding(new Insets(0, 0, 20, 0));
        root.setTop(statusContainer);

        // 2. Сборка игровых полей с заголовками
        Label myLabel = new Label("Ваше поле");
        myLabel.setFont(Font.font("Arial", FontWeight.SEMI_BOLD, 14));
        VBox myArea = new VBox(10, myLabel, myGrid.root());
        myArea.setAlignment(Pos.CENTER);

        Label enemyLabel = new Label("Поле противника");
        enemyLabel.setFont(Font.font("Arial", FontWeight.SEMI_BOLD, 14));
        VBox enemyArea = new VBox(10, enemyLabel, enemyGrid.root());
        enemyArea.setAlignment(Pos.CENTER);

        // Распределяем поля по горизонтали с отступом между ними
        HBox boardsContainer = new HBox(40, myArea, enemyArea);
        boardsContainer.setAlignment(Pos.CENTER);
        root.setCenter(boardsContainer);

        // Изначально блокируем интерфейс до команды GAME_START от сервера
        setEnemyBoardInteractive(false);
    }

    public Parent root() {
        return root;
    }

    public Label status() {
        return statusLabel;
    }

    public GridView myGrid() {
        return myGrid;
    }

    public GridView enemyGrid() {
        return enemyGrid;
    }

    public void setEnemyBoardInteractive(boolean interactive) {
        enemyGrid.setInteractive(interactive);
    }
}