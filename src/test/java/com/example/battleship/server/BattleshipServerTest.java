package com.example.battleship.server;

import org.testng.Assert;
import org.testng.annotations.Test;

import java.lang.reflect.Field;
import java.lang.reflect.Method;

/**
 * Unit-тесты для класса {@link BattleshipServer}.
 * Проверяют структуру класса, значение порта и наличие публичного метода main через рефлексию.
 */
public class BattleshipServerTest {

    /**
     * Проверяет, что объект класса BattleshipServer не равен null.
     */
    @Test
    public void serverClassNotNull() {
        Assert.assertNotNull(BattleshipServer.class);
    }

    /**
     * Проверяет, что значение приватного поля PORT равно 5555.
     */
    @Test
    public void serverPortIs5555() throws Exception {
        Field portField = BattleshipServer.class.getDeclaredField("PORT");
        portField.setAccessible(true);
        Assert.assertEquals(portField.getInt(null), 5555);
    }

    /**
     * Проверяет, что класс содержит публичный статический метод main.
     */
    @Test
    public void serverHasPublicMainMethod() throws Exception {
        Method main = BattleshipServer.class.getMethod("main", String[].class);
        Assert.assertNotNull(main);
    }

    /**
     * Проверяет, что класс BattleshipServer объявлен как final.
     */
    @Test
    public void serverClassIsFinal() {
        Assert.assertTrue(java.lang.reflect.Modifier.isFinal(BattleshipServer.class.getModifiers()));
    }

    /**
     * Проверяет, что поле PORT объявлено как final.
     */
    @Test
    public void portFieldIsFinal() throws Exception {
        Field portField = BattleshipServer.class.getDeclaredField("PORT");
        Assert.assertTrue(java.lang.reflect.Modifier.isFinal(portField.getModifiers()));
    }
}
