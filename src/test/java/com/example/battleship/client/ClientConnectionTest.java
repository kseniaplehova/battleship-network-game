package com.example.battleship.client;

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
 * Unit-тесты для класса {@link ClientConnection}.
 * Проверяют создание соединения, корректность кодирования отправляемых сообщений и структуру класса.
 */
public class ClientConnectionTest {

    private static ServerSocket serverSocket;
    private static Socket serverSideSocket;
    private static BufferedReader serverReader;
    private static ClientConnection connection;

    /**
     * Создаёт реальный серверный сокет и {@link ClientConnection} к нему перед запуском тестов класса.
     */
    @BeforeClass(alwaysRun = true)
    public static void setUp() throws Exception {
        serverSocket = new ServerSocket(0);
        int port = serverSocket.getLocalPort();
        Thread acceptor = new Thread(() -> {
            try {
                serverSideSocket = serverSocket.accept();
                serverReader = new BufferedReader(
                        new InputStreamReader(serverSideSocket.getInputStream(), StandardCharsets.UTF_8));
            } catch (Exception ignored) {}
        });
        acceptor.setDaemon(true);
        acceptor.start();
        connection = new ClientConnection("localhost", port, msg -> {});
        acceptor.join(3000);
    }

    /**
     * Закрывает соединение и серверный сокет после завершения всех тестов класса.
     */
    @AfterClass(alwaysRun = true)
    public static void tearDown() throws Exception {
        connection.close();
        serverSocket.close();
    }

    /**
     * Проверяет, что экземпляр {@link ClientConnection} создаётся без исключений.
     */
    @Test
    public void connectionCreatedSuccessfully() {
        Assert.assertNotNull(connection);
    }

    /**
     * Проверяет, что сообщение HELLO кодируется и доставляется серверу как строка "HELLO".
     */
    @Test
    public void sendHelloEncodesCorrectly() throws Exception {
        connection.send(new Message(MessageType.HELLO));
        String received = serverReader.readLine();
        Assert.assertEquals(received, "HELLO");
    }

    /**
     * Проверяет, что сообщение SHOT с координатами кодируется корректно.
     */
    @Test(dependsOnMethods = "sendHelloEncodesCorrectly")
    public void sendShotWithPayloadEncodesCorrectly() throws Exception {
        connection.send(new Message(MessageType.SHOT, "3,5"));
        String received = serverReader.readLine();
        Assert.assertEquals(received, "SHOT:3,5");
    }

    /**
     * Проверяет, что сообщение TURN с нагрузкой кодируется корректно.
     */
    @Test(dependsOnMethods = "sendShotWithPayloadEncodesCorrectly")
    public void sendTurnMessageEncodesCorrectly() throws Exception {
        connection.send(new Message(MessageType.TURN, "YOU"));
        String received = serverReader.readLine();
        Assert.assertEquals(received, "TURN:YOU");
    }

    /**
     * Проверяет, что класс {@link ClientConnection} объявлен как final.
     */
    @Test
    public void connectionClassIsFinal() {
        Assert.assertTrue(java.lang.reflect.Modifier.isFinal(ClientConnection.class.getModifiers()));
    }
}
