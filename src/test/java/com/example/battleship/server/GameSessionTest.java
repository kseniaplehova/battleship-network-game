package com.example.battleship.server;

import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.lang.reflect.Field;
import java.net.ServerSocket;
import java.net.Socket;

/**
 * Unit-тесты для класса {@link GameSession}.
 * Проверяют начальное состояние сессии, доступность полей игроков и досок через рефлексию, а также метод finish.
 */
public class GameSessionTest {

    private static Socket clientSock1;
    private static Socket clientSock2;
    private static ClientHandler handler1;
    private static ClientHandler handler2;
    private static GameSession session;

    /**
     * Создаёт реальные сокеты, инициализирует обработчики и игровую сессию перед запуском тестов класса.
     */
    @BeforeClass(alwaysRun = true)
    public static void setUp() throws Exception {
        ServerSocket ss = new ServerSocket(0);
        int port = ss.getLocalPort();
        Thread acceptor = new Thread(() -> {
            try {
                Socket s1 = ss.accept();
                Socket s2 = ss.accept();
                handler1 = new ClientHandler(s1);
                handler2 = new ClientHandler(s2);
                ss.close();
            } catch (Exception ignored) {}
        });
        acceptor.setDaemon(true);
        acceptor.start();
        clientSock1 = new Socket("localhost", port);
        clientSock2 = new Socket("localhost", port);
        acceptor.join(3000);
        session = new GameSession(handler1, handler2);
    }

    /**
     * Закрывает клиентские сокеты после завершения всех тестов класса.
     */
    @AfterClass(alwaysRun = true)
    public static void cleanup() throws Exception {
        clientSock1.close();
        clientSock2.close();
    }

    /**
     * Проверяет, что экземпляр {@link GameSession} создаётся без исключений.
     */
    @Test
    public void sessionNotNull() {
        Assert.assertNotNull(session);
    }

    /**
     * Проверяет, что поле isFinished имеет значение false сразу после создания сессии.
     */
    @Test
    public void notFinishedInitially() throws Exception {
        Field f = GameSession.class.getDeclaredField("isFinished");
        f.setAccessible(true);
        Assert.assertFalse((Boolean) f.get(session));
    }

    /**
     * Проверяет, что приватное поле p1 ссылается на не-null обработчик первого игрока.
     */
    @Test
    public void player1HandlerNotNull() throws Exception {
        Field f = GameSession.class.getDeclaredField("p1");
        f.setAccessible(true);
        Assert.assertNotNull(f.get(session));
    }

    /**
     * Проверяет, что приватное поле p2 ссылается на не-null обработчик второго игрока.
     */
    @Test
    public void player2HandlerNotNull() throws Exception {
        Field f = GameSession.class.getDeclaredField("p2");
        f.setAccessible(true);
        Assert.assertNotNull(f.get(session));
    }

    /**
     * Проверяет, что приватное поле p1Board содержит не-null доску первого игрока.
     */
    @Test
    public void player1BoardNotNull() throws Exception {
        Field f = GameSession.class.getDeclaredField("p1Board");
        f.setAccessible(true);
        Assert.assertNotNull(f.get(session));
    }

    /**
     * Проверяет, что приватное поле p2Board содержит не-null доску второго игрока.
     */
    @Test
    public void player2BoardNotNull() throws Exception {
        Field f = GameSession.class.getDeclaredField("p2Board");
        f.setAccessible(true);
        Assert.assertNotNull(f.get(session));
    }

    /**
     * Проверяет, что вызов finish устанавливает поле isFinished в true.
     */
    @Test
    public void finishSetsIsFinished() throws Exception {
        GameSession fresh = new GameSession(handler1, handler2);
        fresh.finish(handler1, "disconnect");
        Field f = GameSession.class.getDeclaredField("isFinished");
        f.setAccessible(true);
        Assert.assertTrue((Boolean) f.get(fresh));
    }

    /**
     * Проверяет, что класс {@link GameSession} объявлен как final.
     */
    @Test
    public void sessionClassIsFinal() {
        Assert.assertTrue(java.lang.reflect.Modifier.isFinal(GameSession.class.getModifiers()));
    }
}
