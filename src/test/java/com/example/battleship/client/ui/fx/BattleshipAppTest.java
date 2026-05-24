package com.example.battleship.client.ui.fx;

import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Unit-тесты для класса {@link BattleshipApp}.
 * Проверяют создание экземпляра приложения, безопасность метода stop и структуру класса.
 */
public class BattleshipAppTest {

    /**
     * Проверяет, что экземпляр {@link BattleshipApp} создаётся без исключений.
     */
    @Test
    public void instantiationSucceeds() {
        BattleshipApp app = new BattleshipApp();
        Assert.assertNotNull(app);
    }

    /**
     * Проверяет, что вызов stop() при отсутствии клиента не бросает исключений.
     */
    @Test
    public void stopDoesNotThrowWithNullClient() throws Exception {
        BattleshipApp app = new BattleshipApp();
        app.stop();
        Assert.assertNotNull(app);
    }

    /**
     * Проверяет, что класс {@link BattleshipApp} объявлен как final.
     */
    @Test
    public void appClassIsFinal() {
        Assert.assertTrue(java.lang.reflect.Modifier.isFinal(BattleshipApp.class.getModifiers()));
    }

    /**
     * Проверяет, что {@link BattleshipApp} является наследником {@link javafx.application.Application}.
     */
    @Test
    public void appExtendsApplication() {
        Assert.assertTrue(javafx.application.Application.class.isAssignableFrom(BattleshipApp.class));
    }
}
