package com.example.battleship.client;

import com.example.battleship.server.protocol.Message;
import com.example.battleship.server.protocol.MessageType;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/**
 * Unit-тесты для класса {@link ClientController}.
 * Проверяют начальное состояние, обработку входящих сообщений и вызов зарегистрированных обратных вызовов.
 */
public class ClientControllerTest {

    private ClientController controller;

    /**
     * Создаёт новый экземпляр {@link ClientController} без соединения перед каждым тестом.
     */
    @BeforeMethod
    public void setUp() {
        controller = new ClientController(null);
    }

    /**
     * Проверяет, что начальное значение роли равно null.
     */
    @Test
    public void initialRoleIsNull() {
        Assert.assertNull(controller.role());
    }

    /**
     * Проверяет, что начальное значение флага isMyTurn равно false.
     */
    @Test
    public void initialMyTurnIsFalse() {
        Assert.assertFalse(controller.isMyTurn());
    }

    /**
     * Проверяет, что сообщение GAME_START с нагрузкой "PLAYER1" устанавливает роль "PLAYER1".
     */
    @Test
    public void onMessageGameStartSetsRolePlayer1() {
        controller.onMessage(new Message(MessageType.GAME_START, "PLAYER1"));
        Assert.assertEquals(controller.role(), "PLAYER1");
    }

    /**
     * Проверяет, что сообщение GAME_START с нагрузкой "PLAYER2" устанавливает роль "PLAYER2".
     */
    @Test
    public void onMessageGameStartSetsRolePlayer2() {
        controller.onMessage(new Message(MessageType.GAME_START, "PLAYER2"));
        Assert.assertEquals(controller.role(), "PLAYER2");
    }

    /**
     * Проверяет, что сообщение TURN с нагрузкой "YOU" устанавливает isMyTurn в true.
     */
    @Test
    public void onMessageTurnYouSetsMyTurnTrue() {
        controller.onMessage(new Message(MessageType.TURN, "YOU"));
        Assert.assertTrue(controller.isMyTurn());
    }

    /**
     * Проверяет, что сообщение TURN с нагрузкой "ENEMY" устанавливает isMyTurn в false.
     */
    @Test
    public void onMessageTurnEnemySetsMyTurnFalse() {
        controller.onMessage(new Message(MessageType.TURN, "ENEMY"));
        Assert.assertFalse(controller.isMyTurn());
    }

    /**
     * Проверяет, что сообщение GAME_START вызывает зарегистрированный обратный вызов onGameStarted.
     */
    @Test
    public void onMessageGameStartTriggersCallback() {
        AtomicBoolean called = new AtomicBoolean(false);
        controller.setOnGameStarted(() -> called.set(true));
        controller.onMessage(new Message(MessageType.GAME_START, "PLAYER1"));
        Assert.assertTrue(called.get());
    }

    /**
     * Проверяет, что сообщение TURN вызывает зарегистрированный обратный вызов onTurnChanged.
     */
    @Test
    public void onMessageTurnChangedTriggersCallback() {
        AtomicBoolean called = new AtomicBoolean(false);
        controller.setOnTurnChanged(() -> called.set(true));
        controller.onMessage(new Message(MessageType.TURN, "YOU"));
        Assert.assertTrue(called.get());
    }

    /**
     * Проверяет, что сообщение SHOT_RESULT вызывает обратный вызов onShotResult с корректной нагрузкой.
     */
    @Test
    public void onMessageShotResultTriggersCallbackWithPayload() {
        AtomicReference<String> result = new AtomicReference<>();
        controller.setOnShotResult(result::set);
        controller.onMessage(new Message(MessageType.SHOT_RESULT, "3,5:HIT"));
        Assert.assertEquals(result.get(), "3,5:HIT");
    }

    /**
     * Проверяет, что сообщение ENEMY_SHOT вызывает обратный вызов onEnemyShot с корректной нагрузкой.
     */
    @Test
    public void onMessageEnemyShotTriggersCallbackWithPayload() {
        AtomicReference<String> result = new AtomicReference<>();
        controller.setOnEnemyShot(result::set);
        controller.onMessage(new Message(MessageType.ENEMY_SHOT, "2,3:MISS"));
        Assert.assertEquals(result.get(), "2,3:MISS");
    }

    /**
     * Проверяет, что сообщение GAME_END вызывает обратный вызов onGameEnded с корректной нагрузкой.
     */
    @Test
    public void onMessageGameEndTriggersCallbackWithPayload() {
        AtomicReference<String> result = new AtomicReference<>();
        controller.setOnGameEnded(result::set);
        controller.onMessage(new Message(MessageType.GAME_END, "YOU_WIN"));
        Assert.assertEquals(result.get(), "YOU_WIN");
    }

    /**
     * Проверяет, что сообщение ERROR вызывает обратный вызов onErrorOccurred с корректной нагрузкой.
     */
    @Test
    public void onMessageErrorTriggersCallbackWithPayload() {
        AtomicReference<String> result = new AtomicReference<>();
        controller.setOnErrorOccurred(result::set);
        controller.onMessage(new Message(MessageType.ERROR, "some error"));
        Assert.assertEquals(result.get(), "some error");
    }

    /**
     * Проверяет, что прямой вызов onError передаёт сообщение в зарегистрированный обратный вызов.
     */
    @Test
    public void onErrorTriggersCallback() {
        AtomicReference<String> result = new AtomicReference<>();
        controller.setOnErrorOccurred(result::set);
        controller.onError("internal error");
        Assert.assertEquals(result.get(), "internal error");
    }

    /**
     * Проверяет, что передача null в setConnection не бросает исключений и не меняет состояние isMyTurn.
     */
    @Test
    public void setConnectionAcceptsNull() {
        controller.setConnection(null);
        Assert.assertFalse(controller.isMyTurn());
    }

    /**
     * Проверяет, что класс {@link ClientController} объявлен как final.
     */
    @Test
    public void controllerClassIsFinal() {
        Assert.assertTrue(java.lang.reflect.Modifier.isFinal(ClientController.class.getModifiers()));
    }
}
