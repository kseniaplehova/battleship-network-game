package com.example.battleship.client;

import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Unit-тесты для класса {@link BattleshipClient}.
 * Проверяют создание клиента, жизненный цикл контроллера и безопасность завершения без подключения.
 */
public class BattleshipClientTest {

    /**
     * Проверяет, что экземпляр {@link BattleshipClient} создаётся без исключений.
     */
    @Test
    public void instantiationSucceeds() {
        Assert.assertNotNull(new BattleshipClient());
    }

    /**
     * Проверяет, что контроллер равен null до вызова prepare().
     */
    @Test
    public void controllerIsNullBeforePrepare() {
        BattleshipClient client = new BattleshipClient();
        Assert.assertNull(client.controller());
    }

    /**
     * Проверяет, что после вызова prepare() контроллер не равен null.
     */
    @Test
    public void prepareCreatesController() {
        BattleshipClient client = new BattleshipClient();
        client.prepare();
        Assert.assertNotNull(client.controller());
    }

    /**
     * Проверяет, что после prepare() флаг isMyTurn контроллера равен false.
     */
    @Test
    public void prepareControllerIsMyTurnFalse() {
        BattleshipClient client = new BattleshipClient();
        client.prepare();
        Assert.assertFalse(client.controller().isMyTurn());
    }

    /**
     * Проверяет, что вызов stop() при отсутствии подключения не бросает исключений.
     */
    @Test
    public void stopDoesNotThrowWhenConnectionNull() {
        BattleshipClient client = new BattleshipClient();
        client.stop();
        Assert.assertNotNull(client);
    }

    /**
     * Проверяет, что класс {@link BattleshipClient} объявлен как final.
     */
    @Test
    public void clientClassIsFinal() {
        Assert.assertTrue(java.lang.reflect.Modifier.isFinal(BattleshipClient.class.getModifiers()));
    }
}
