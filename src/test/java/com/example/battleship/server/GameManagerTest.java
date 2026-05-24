package com.example.battleship.server;

import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.lang.reflect.Field;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Queue;

/**
 * Unit-тесты для класса {@link GameManager}.
 * Проверяют создание экземпляра, регистрацию обработчиков и начальное состояние очереди ожидания.
 */
public class GameManagerTest {

    private static Socket clientSocket1;
    private static Socket clientSocket2;
    private static Socket serverSideSocket1;
    private static Socket serverSideSocket2;
    private static ClientHandler handler1;
    private static ClientHandler handler2;

    /**
     * Создаёт пару реальных сокетных соединений и {@link ClientHandler} перед запуском тестов класса.
     */
    @BeforeClass(alwaysRun = true)
    public static void createHandlers() throws Exception {
        ServerSocket serverSocket = new ServerSocket(0);
        int port = serverSocket.getLocalPort();
        Thread acceptor = new Thread(() -> {
            try {
                serverSideSocket1 = serverSocket.accept();
                serverSideSocket2 = serverSocket.accept();
                serverSocket.close();
            } catch (Exception ignored) {}
        });
        acceptor.setDaemon(true);
        acceptor.start();
        clientSocket1 = new Socket("localhost", port);
        clientSocket2 = new Socket("localhost", port);
        acceptor.join(3000);
        handler1 = new ClientHandler(serverSideSocket1);
        handler2 = new ClientHandler(serverSideSocket2);
    }

    /**
     * Закрывает клиентские сокеты после завершения всех тестов класса.
     */
    @AfterClass(alwaysRun = true)
    public static void cleanup() throws Exception {
        clientSocket1.close();
        clientSocket2.close();
    }

    /**
     * Проверяет, что экземпляр {@link GameManager} создаётся без исключений.
     */
    @Test
    public void instantiationSucceeds() {
        Assert.assertNotNull(new GameManager());
    }

    /**
     * Проверяет, что после регистрации одного обработчика очередь ожидания содержит 1 элемент.
     */
    @Test
    public void registerOneHandlerAddsToQueue() throws Exception {
        GameManager manager = new GameManager();
        manager.register(handler1);
        Field waitingField = GameManager.class.getDeclaredField("waiting");
        waitingField.setAccessible(true);
        Queue<?> waiting = (Queue<?>) waitingField.get(manager);
        Assert.assertEquals(waiting.size(), 1);
    }

    /**
     * Проверяет, что класс {@link GameManager} объявлен как final.
     */
    @Test
    public void gameManagerClassIsFinal() {
        Assert.assertTrue(java.lang.reflect.Modifier.isFinal(GameManager.class.getModifiers()));
    }

    /**
     * Проверяет, что очередь ожидания нового экземпляра {@link GameManager} пуста.
     */
    @Test
    public void waitingQueueInitiallyEmpty() throws Exception {
        GameManager manager = new GameManager();
        Field waitingField = GameManager.class.getDeclaredField("waiting");
        waitingField.setAccessible(true);
        Queue<?> waiting = (Queue<?>) waitingField.get(manager);
        Assert.assertTrue(waiting.isEmpty());
    }
}
