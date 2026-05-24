package com.example.battleship.server;

import com.example.battleship.server.protocol.Message;
import com.example.battleship.server.protocol.MessageType;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.charset.StandardCharsets;

/**
 * Unit-тесты для класса {@link ClientHandler}.
 * Проверяют создание обработчика, отправку сообщений через сокет и структуру класса.
 */
public class ClientHandlerTest {

    private static Socket serverSideSocket;
    private static Socket clientSocket;
    private static ClientHandler handler;
    private static BufferedReader clientReader;

    /**
     * Создаёт реальное сокетное соединение и инициализирует {@link ClientHandler} перед запуском тестов класса.
     */
    @BeforeClass(alwaysRun = true)
    public static void setUp() throws Exception {
        ServerSocket serverSocket = new ServerSocket(0);
        int port = serverSocket.getLocalPort();
        Thread acceptor = new Thread(() -> {
            try {
                serverSideSocket = serverSocket.accept();
                serverSocket.close();
            } catch (Exception ignored) {}
        });
        acceptor.setDaemon(true);
        acceptor.start();
        clientSocket = new Socket("localhost", port);
        clientReader = new BufferedReader(
                new InputStreamReader(clientSocket.getInputStream(), StandardCharsets.UTF_8));
        acceptor.join(3000);
        handler = new ClientHandler(serverSideSocket);
    }

    /**
     * Закрывает клиентский сокет после завершения всех тестов класса.
     */
    @AfterClass(alwaysRun = true)
    public static void tearDown() throws Exception {
        clientSocket.close();
    }

    /**
     * Проверяет, что экземпляр {@link ClientHandler} создаётся без исключений.
     */
    @Test
    public void handlerCreatedSuccessfully() {
        Assert.assertNotNull(handler);
    }

    /**
     * Проверяет, что вызов setGameSession(null) не бросает исключений.
     */
    @Test
    public void setGameSessionDoesNotThrow() {
        handler.setGameSession(null);
        Assert.assertNotNull(handler);
    }

    /**
     * Проверяет, что отправка сообщения HELLO записывает строку "HELLO" в сокет.
     */
    @Test
    public void sendHelloMessageWritesToSocket() throws Exception {
        handler.send(new Message(MessageType.HELLO));
        String received = clientReader.readLine();
        Assert.assertEquals(received, "HELLO");
    }

    /**
     * Проверяет, что сообщение SHOT с координатами кодируется и передаётся корректно.
     */
    @Test(dependsOnMethods = "sendHelloMessageWritesToSocket")
    public void sendShotMessageEncodesPayload() throws Exception {
        handler.send(new Message(MessageType.SHOT, "3,5"));
        String received = clientReader.readLine();
        Assert.assertEquals(received, "SHOT:3,5");
    }

    /**
     * Проверяет, что класс {@link ClientHandler} объявлен как final.
     */
    @Test
    public void handlerClassIsFinal() {
        Assert.assertTrue(java.lang.reflect.Modifier.isFinal(ClientHandler.class.getModifiers()));
    }
}
