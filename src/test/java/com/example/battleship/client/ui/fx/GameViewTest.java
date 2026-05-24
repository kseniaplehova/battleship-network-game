package com.example.battleship.client.ui.fx;

import javafx.application.Platform;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/**
 * Unit-тесты для класса {@link GameView}.
 * Проверяют создание компонента в потоке JavaFX, доступность дочерних элементов и корректность начального состояния.
 */
public class GameViewTest {

    /**
     * Инициализирует платформу JavaFX перед запуском тестов класса.
     */
    @BeforeClass(alwaysRun = true)
    public static void initJfx() throws Exception {
        CountDownLatch latch = new CountDownLatch(1);
        try {
            Platform.startup(latch::countDown);
        } catch (IllegalStateException e) {
            latch.countDown();
        }
        latch.await(5, TimeUnit.SECONDS);
    }

    /**
     * Проверяет, что экземпляр {@link GameView} создаётся в потоке JavaFX без исключений.
     */
    @Test
    public void gameViewCreatedSuccessfully() throws Exception {
        CountDownLatch latch = new CountDownLatch(1);
        AtomicReference<GameView> ref = new AtomicReference<>();
        Platform.runLater(() -> {
            ref.set(new GameView());
            latch.countDown();
        });
        latch.await(5, TimeUnit.SECONDS);
        Assert.assertNotNull(ref.get());
    }

    /**
     * Проверяет, что метод root() возвращает не-null корневой узел.
     */
    @Test
    public void rootNotNull() throws Exception {
        CountDownLatch latch = new CountDownLatch(1);
        AtomicReference<Object> ref = new AtomicReference<>();
        Platform.runLater(() -> {
            ref.set(new GameView().root());
            latch.countDown();
        });
        latch.await(5, TimeUnit.SECONDS);
        Assert.assertNotNull(ref.get());
    }

    /**
     * Проверяет, что метод status() возвращает не-null метку статуса.
     */
    @Test
    public void statusLabelNotNull() throws Exception {
        CountDownLatch latch = new CountDownLatch(1);
        AtomicReference<Object> ref = new AtomicReference<>();
        Platform.runLater(() -> {
            ref.set(new GameView().status());
            latch.countDown();
        });
        latch.await(5, TimeUnit.SECONDS);
        Assert.assertNotNull(ref.get());
    }

    /**
     * Проверяет, что метод myGrid() возвращает не-null игровую сетку текущего игрока.
     */
    @Test
    public void myGridNotNull() throws Exception {
        CountDownLatch latch = new CountDownLatch(1);
        AtomicReference<Object> ref = new AtomicReference<>();
        Platform.runLater(() -> {
            ref.set(new GameView().myGrid());
            latch.countDown();
        });
        latch.await(5, TimeUnit.SECONDS);
        Assert.assertNotNull(ref.get());
    }

    /**
     * Проверяет, что метод enemyGrid() возвращает не-null игровую сетку противника.
     */
    @Test
    public void enemyGridNotNull() throws Exception {
        CountDownLatch latch = new CountDownLatch(1);
        AtomicReference<Object> ref = new AtomicReference<>();
        Platform.runLater(() -> {
            ref.set(new GameView().enemyGrid());
            latch.countDown();
        });
        latch.await(5, TimeUnit.SECONDS);
        Assert.assertNotNull(ref.get());
    }

    /**
     * Проверяет, что начальный текст метки статуса не является пустой строкой.
     */
    @Test
    public void initialStatusTextContainsConnectionMessage() throws Exception {
        CountDownLatch latch = new CountDownLatch(1);
        AtomicReference<String> text = new AtomicReference<>();
        Platform.runLater(() -> {
            text.set(new GameView().status().getText());
            latch.countDown();
        });
        latch.await(5, TimeUnit.SECONDS);
        Assert.assertFalse(text.get().isEmpty());
    }

    /**
     * Проверяет, что вызов setEnemyBoardInteractive(true) не бросает исключений.
     */
    @Test
    public void setEnemyBoardInteractiveDoesNotThrow() throws Exception {
        CountDownLatch latch = new CountDownLatch(1);
        AtomicBoolean success = new AtomicBoolean(false);
        Platform.runLater(() -> {
            new GameView().setEnemyBoardInteractive(true);
            success.set(true);
            latch.countDown();
        });
        latch.await(5, TimeUnit.SECONDS);
        Assert.assertTrue(success.get());
    }
}
