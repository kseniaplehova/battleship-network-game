package com.example.battleship.server.protocol;

import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Unit-тесты для перечисления {@link MessageType}.
 * Проверяют наличие всех типов сообщений, их имена и количество констант.
 */
public class MessageTypeTest {

    /**
     * Проверяет, что константа HELLO имеет корректное имя.
     */
    @Test
    public void helloValueExists() {
        Assert.assertEquals(MessageType.HELLO.name(), "HELLO");
    }

    /**
     * Проверяет, что константа ERROR имеет корректное имя.
     */
    @Test
    public void errorValueExists() {
        Assert.assertEquals(MessageType.ERROR.name(), "ERROR");
    }

    /**
     * Проверяет, что константа DISCONNECT имеет корректное имя.
     */
    @Test
    public void disconnectValueExists() {
        Assert.assertEquals(MessageType.DISCONNECT.name(), "DISCONNECT");
    }

    /**
     * Проверяет, что константа WAITING имеет корректное имя.
     */
    @Test
    public void waitingValueExists() {
        Assert.assertEquals(MessageType.WAITING.name(), "WAITING");
    }

    /**
     * Проверяет, что константа GAME_START имеет корректное имя.
     */
    @Test
    public void gameStartValueExists() {
        Assert.assertEquals(MessageType.GAME_START.name(), "GAME_START");
    }

    /**
     * Проверяет, что константа PLACE_SHIP имеет корректное имя.
     */
    @Test
    public void placeShipValueExists() {
        Assert.assertEquals(MessageType.PLACE_SHIP.name(), "PLACE_SHIP");
    }

    /**
     * Проверяет, что константа SHIPS_READY имеет корректное имя.
     */
    @Test
    public void shipsReadyValueExists() {
        Assert.assertEquals(MessageType.SHIPS_READY.name(), "SHIPS_READY");
    }

    /**
     * Проверяет, что константа SHOT имеет корректное имя.
     */
    @Test
    public void shotValueExists() {
        Assert.assertEquals(MessageType.SHOT.name(), "SHOT");
    }

    /**
     * Проверяет, что константа SHOT_RESULT имеет корректное имя.
     */
    @Test
    public void shotResultValueExists() {
        Assert.assertEquals(MessageType.SHOT_RESULT.name(), "SHOT_RESULT");
    }

    /**
     * Проверяет, что константа ENEMY_SHOT имеет корректное имя.
     */
    @Test
    public void enemyShotValueExists() {
        Assert.assertEquals(MessageType.ENEMY_SHOT.name(), "ENEMY_SHOT");
    }

    /**
     * Проверяет, что константа TURN имеет корректное имя.
     */
    @Test
    public void turnValueExists() {
        Assert.assertEquals(MessageType.TURN.name(), "TURN");
    }

    /**
     * Проверяет, что константа GAME_END имеет корректное имя.
     */
    @Test
    public void gameEndValueExists() {
        Assert.assertEquals(MessageType.GAME_END.name(), "GAME_END");
    }

    /**
     * Проверяет, что перечисление содержит ровно 12 констант.
     */
    @Test
    public void valuesCountIsTwelve() {
        Assert.assertEquals(MessageType.values().length, 12);
    }

    /**
     * Проверяет, что метод valueOf возвращает HELLO по строке "HELLO".
     */
    @Test
    public void valueOfHello() {
        Assert.assertEquals(MessageType.valueOf("HELLO"), MessageType.HELLO);
    }
}
