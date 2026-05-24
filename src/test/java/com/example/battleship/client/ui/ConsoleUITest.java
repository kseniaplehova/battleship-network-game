package com.example.battleship.client.ui;

import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Unit-тесты для класса {@link ConsoleUI}.
 * Проверяют создание экземпляра, тип объекта и структуру класса.
 */
public class ConsoleUITest {

    /**
     * Проверяет, что экземпляр {@link ConsoleUI} создаётся без исключений.
     */
    @Test
    public void instantiationSucceeds() {
        ConsoleUI ui = new ConsoleUI();
        Assert.assertNotNull(ui);
    }

    /**
     * Проверяет, что созданный объект является экземпляром класса {@link ConsoleUI}.
     */
    @Test
    public void uiIsInstanceOfConsoleUI() {
        Assert.assertTrue(new ConsoleUI() instanceof ConsoleUI);
    }

    /**
     * Проверяет, что класс {@link ConsoleUI} объявлен как final.
     */
    @Test
    public void consoleUiClassIsFinal() {
        Assert.assertTrue(java.lang.reflect.Modifier.isFinal(ConsoleUI.class.getModifiers()));
    }
}
