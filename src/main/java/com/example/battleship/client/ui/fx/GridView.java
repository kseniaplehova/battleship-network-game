package com.example.battleship.client.ui.fx;

import javafx.scene.control.Button;
import javafx.scene.layout.GridPane;
import java.util.function.BiConsumer;

public final class GridView {

    private static final int SIZE = 10;
    private final GridPane gridPane = new GridPane();
    private final Button[][] cells = new Button[SIZE][SIZE];
    private BiConsumer<Integer, Integer> onCellClickListener;

    public GridView() {
        initGrid();
    }

    private void initGrid() {
        for (int y = 0; y < SIZE; y++) {
            for (int x = 0; x < SIZE; x++) {
                Button cell = new Button();
                cell.setPrefSize(35, 35);
                cell.setMinSize(35, 35);

                // Начальный нежно-голубой стиль пустой клетки
                cell.setStyle("-fx-background-color: #e0f7fa; -fx-border-color: #b2ebf2; -fx-border-width: 0.5;");

                int finalX = x;
                int finalY = y;
                cell.setOnAction(e -> {
                    if (onCellClickListener != null) {
                        onCellClickListener.accept(finalX, finalY);
                    }
                });

                cells[x][y] = cell;
                gridPane.add(cell, x, y);
            }
        }
    }

    // Включает или выключает кликабельность всего поля (для переключения ходов)
    public void setInteractive(boolean interactive) {
        gridPane.setDisable(!interactive);
    }

    public void setOnCellClick(BiConsumer<Integer, Integer> listener) {
        this.onCellClickListener = listener;
    }

    public GridPane root() {
        return gridPane;
    }

    // === Визуальное обновление клеток ===

    public void markHit(int x, int y) {
        if (isValid(x, y)) {
            // Мягкий красный цвет при ранении корабля
            cells[x][y].setStyle("-fx-background-color: #ffcdd2; -fx-border-color: #ef9a9a; -fx-text-fill: #b71c1c; -fx-font-weight: bold;");
            cells[x][y].setText("X");
            cells[x][y].setOnAction(null); // Исключаем повторные клики, не ломая GridPane
        }
    }

    public void markMiss(int x, int y) {
        if (isValid(x, y)) {
            // Спокойный серый цвет для промаха
            cells[x][y].setStyle("-fx-background-color: #cfd8dc; -fx-border-color: #b0bec5; -fx-text-fill: #37474f;");
            cells[x][y].setText("•");
            cells[x][y].setOnAction(null); // Клетка больше не кликабельна
        }
    }

    /**
     * Полное уничтожение корабля (опционально окрашиваем в более темный цвет)
     */
    public void markSunk(int x, int y) {
        if (isValid(x, y)) {
            // Темно-красный/бордовый цвет для полностью уничтоженного корабля
            cells[x][y].setStyle("-fx-background-color: #ef5350; -fx-border-color: #c62828; -fx-text-fill: white; -fx-font-weight: bold;");
            cells[x][y].setText("☠");
            cells[x][y].setOnAction(null);
        }
    }

    private boolean isValid(int x, int y) {
        return x >= 0 && x < SIZE && y >= 0 && y < SIZE;
    }
}