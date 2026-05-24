package com.example.battleship.model;

import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Unit-тесты для перечисления {@link GameState}.
 * Проверяют существование всех констант состояния игры и их корректные имена.
 */
public class GameStateTest {

    /**
     * Проверяет, что константа WAITING_FOR_PLAYERS имеет корректное имя.
     */
    @Test
    public void waitingForPlayersExists() {
        Assert.assertEquals(GameState.WAITING_FOR_PLAYERS.name(), "WAITING_FOR_PLAYERS");
    }

    /**
     * Проверяет, что константа PLACING_SHIPS имеет корректное имя.
     */
    @Test
    public void placingShipsExists() {
        Assert.assertEquals(GameState.PLACING_SHIPS.name(), "PLACING_SHIPS");
    }

    /**
     * Проверяет, что константа PLAYER1_TURN имеет корректное имя.
     */
    @Test
    public void player1TurnExists() {
        Assert.assertEquals(GameState.PLAYER1_TURN.name(), "PLAYER1_TURN");
    }

    /**
     * Проверяет, что константа PLAYER2_TURN имеет корректное имя.
     */
    @Test
    public void player2TurnExists() {
        Assert.assertEquals(GameState.PLAYER2_TURN.name(), "PLAYER2_TURN");
    }

    /**
     * Проверяет, что константа FINISHED имеет корректное имя.
     */
    @Test
    public void finishedExists() {
        Assert.assertEquals(GameState.FINISHED.name(), "FINISHED");
    }

    /**
     * Проверяет, что перечисление содержит ровно 5 состояний.
     */
    @Test
    public void valuesCountIsFive() {
        Assert.assertEquals(GameState.values().length, 5);
    }

    /**
     * Проверяет, что метод valueOf возвращает WAITING_FOR_PLAYERS по соответствующей строке.
     */
    @Test
    public void valueOfWaiting() {
        Assert.assertEquals(GameState.valueOf("WAITING_FOR_PLAYERS"), GameState.WAITING_FOR_PLAYERS);
    }

    /**
     * Проверяет, что метод valueOf возвращает FINISHED по строке "FINISHED".
     */
    @Test
    public void valueOfFinished() {
        Assert.assertEquals(GameState.valueOf("FINISHED"), GameState.FINISHED);
    }
}
