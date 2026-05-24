package com.example.battleship.client.ui.fx;

import com.example.battleship.client.ClientController;
import com.example.battleship.server.protocol.Message;
import com.example.battleship.server.protocol.MessageType;
import javafx.application.Platform;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/**
 * Unit-тесты для класса {@link FxControllerBinder}.
 * Проверяют создание связки контроллер–представление и корректность обновления UI через обратные вызовы.
 */
public class FxControllerBinderTest {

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
     * Проверяет, что экземпляр {@link FxControllerBinder} создаётся без исключений.
     */
    @Test
    public void binderCreatesWithoutException() throws Exception {
        CountDownLatch latch = new CountDownLatch(1);
        AtomicBoolean success = new AtomicBoolean(false);
        Platform.runLater(() -> {
            new FxControllerBinder(new ClientController(null), new GameView());
            success.set(true);
            latch.countDown();
        });
        latch.await(5, TimeUnit.SECONDS);
        Assert.assertTrue(success.get());
    }

    /**
     * Проверяет, что после получения GAME_START статус в UI содержит роль игрока.
     */
    @Test
    public void binderSetsGameStartedCallback() throws Exception {
        CountDownLatch latch = new CountDownLatch(1);
        AtomicReference<String> statusText = new AtomicReference<>();
        Platform.runLater(() -> {
            ClientController controller = new ClientController(null);
            GameView view = new GameView();
            new FxControllerBinder(controller, view);
            controller.onMessage(new Message(MessageType.GAME_START, "PLAYER1"));
            Platform.runLater(() -> {
                statusText.set(view.status().getText());
                latch.countDown();
            });
        });
        latch.await(5, TimeUnit.SECONDS);
        Assert.assertTrue(statusText.get().contains("PLAYER1"));
    }

    /**
     * Проверяет, что после получения GAME_END статус в UI содержит сообщение об окончании игры.
     */
    @Test
    public void binderSetsGameEndedCallback() throws Exception {
        CountDownLatch latch = new CountDownLatch(1);
        AtomicReference<String> statusText = new AtomicReference<>();
        Platform.runLater(() -> {
            ClientController controller = new ClientController(null);
            GameView view = new GameView();
            new FxControllerBinder(controller, view);
            controller.onMessage(new Message(MessageType.GAME_END, "Победа!"));
            Platform.runLater(() -> {
                statusText.set(view.status().getText());
                latch.countDown();
            });
        });
        latch.await(5, TimeUnit.SECONDS);
        Assert.assertTrue(statusText.get().contains("Победа!"));
    }

    /**
     * Проверяет, что после получения ERROR статус в UI содержит текст ошибки.
     */
    @Test
    public void binderSetsErrorCallback() throws Exception {
        CountDownLatch latch = new CountDownLatch(1);
        AtomicReference<String> statusText = new AtomicReference<>();
        Platform.runLater(() -> {
            ClientController controller = new ClientController(null);
            GameView view = new GameView();
            new FxControllerBinder(controller, view);
            controller.onMessage(new Message(MessageType.ERROR, "test error"));
            Platform.runLater(() -> {
                statusText.set(view.status().getText());
                latch.countDown();
            });
        });
        latch.await(5, TimeUnit.SECONDS);
        Assert.assertTrue(statusText.get().contains("test error"));
    }

    /**
     * Проверяет, что класс {@link FxControllerBinder} объявлен как final.
     */
    @Test
    public void binderClassIsFinal() {
        Assert.assertTrue(java.lang.reflect.Modifier.isFinal(FxControllerBinder.class.getModifiers()));
    }
}
