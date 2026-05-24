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
 * Unit-тесты для класса {@link GridView}.
 * Проверяют создание компонента в потоке JavaFX, установку интерактивности, отметку ячеек и обработчика кликов.
 */
public class GridViewTest {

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
     * Проверяет, что экземпляр {@link GridView} создаётся в потоке JavaFX без исключений.
     */
    @Test
    public void gridViewCreatedSuccessfully() throws Exception {
        CountDownLatch latch = new CountDownLatch(1);
        AtomicReference<GridView> ref = new AtomicReference<>();
        Platform.runLater(() -> {
            ref.set(new GridView());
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
            ref.set(new GridView().root());
            latch.countDown();
        });
        latch.await(5, TimeUnit.SECONDS);
        Assert.assertNotNull(ref.get());
    }

    /**
     * Проверяет, что вызов setInteractive(true) не бросает исключений.
     */
    @Test
    public void setInteractiveTrueDoesNotThrow() throws Exception {
        CountDownLatch latch = new CountDownLatch(1);
        AtomicBoolean success = new AtomicBoolean(false);
        Platform.runLater(() -> {
            new GridView().setInteractive(true);
            success.set(true);
            latch.countDown();
        });
        latch.await(5, TimeUnit.SECONDS);
        Assert.assertTrue(success.get());
    }

    /**
     * Проверяет, что вызов setInteractive(false) не бросает исключений.
     */
    @Test
    public void setInteractiveFalseDoesNotThrow() throws Exception {
        CountDownLatch latch = new CountDownLatch(1);
        AtomicBoolean success = new AtomicBoolean(false);
        Platform.runLater(() -> {
            new GridView().setInteractive(false);
            success.set(true);
            latch.countDown();
        });
        latch.await(5, TimeUnit.SECONDS);
        Assert.assertTrue(success.get());
    }

    /**
     * Проверяет, что вызов markHit(0, 0) на корректных координатах не бросает исключений.
     */
    @Test
    public void markHitDoesNotThrow() throws Exception {
        CountDownLatch latch = new CountDownLatch(1);
        AtomicBoolean success = new AtomicBoolean(false);
        Platform.runLater(() -> {
            new GridView().markHit(0, 0);
            success.set(true);
            latch.countDown();
        });
        latch.await(5, TimeUnit.SECONDS);
        Assert.assertTrue(success.get());
    }

    /**
     * Проверяет, что вызов markMiss(5, 5) не бросает исключений.
     */
    @Test
    public void markMissDoesNotThrow() throws Exception {
        CountDownLatch latch = new CountDownLatch(1);
        AtomicBoolean success = new AtomicBoolean(false);
        Platform.runLater(() -> {
            new GridView().markMiss(5, 5);
            success.set(true);
            latch.countDown();
        });
        latch.await(5, TimeUnit.SECONDS);
        Assert.assertTrue(success.get());
    }

    /**
     * Проверяет, что вызов markSunk(9, 9) не бросает исключений.
     */
    @Test
    public void markSunkDoesNotThrow() throws Exception {
        CountDownLatch latch = new CountDownLatch(1);
        AtomicBoolean success = new AtomicBoolean(false);
        Platform.runLater(() -> {
            new GridView().markSunk(9, 9);
            success.set(true);
            latch.countDown();
        });
        latch.await(5, TimeUnit.SECONDS);
        Assert.assertTrue(success.get());
    }

    /**
     * Проверяет, что вызов markHit с координатами вне границ молча игнорируется.
     */
    @Test
    public void markHitOutOfBoundsIgnored() throws Exception {
        CountDownLatch latch = new CountDownLatch(1);
        AtomicBoolean success = new AtomicBoolean(false);
        Platform.runLater(() -> {
            new GridView().markHit(10, 10);
            success.set(true);
            latch.countDown();
        });
        latch.await(5, TimeUnit.SECONDS);
        Assert.assertTrue(success.get());
    }

    /**
     * Проверяет, что вызов setOnCellClick с лямбда-обработчиком не бросает исключений.
     */
    @Test
    public void setOnCellClickDoesNotThrow() throws Exception {
        CountDownLatch latch = new CountDownLatch(1);
        AtomicBoolean success = new AtomicBoolean(false);
        Platform.runLater(() -> {
            new GridView().setOnCellClick((x, y) -> {});
            success.set(true);
            latch.countDown();
        });
        latch.await(5, TimeUnit.SECONDS);
        Assert.assertTrue(success.get());
    }
}
