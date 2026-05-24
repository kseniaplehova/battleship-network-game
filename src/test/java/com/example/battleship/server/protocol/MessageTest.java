package com.example.battleship.server.protocol;

import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Unit-тесты для класса {@link Message}.
 * Проверяют корректность хранения типа и полезной нагрузки, поведение по умолчанию и граничные условия.
 */
public class MessageTest {

    /**
     * Проверяет, что тип сообщения сохраняется корректно при создании через двухаргументный конструктор.
     */
    @Test
    public void typeStoredCorrectly() {
        Message msg = new Message(MessageType.HELLO, "payload");
        Assert.assertEquals(msg.type(), MessageType.HELLO);
    }

    /**
     * Проверяет, что полезная нагрузка сохраняется корректно при создании через двухаргументный конструктор.
     */
    @Test
    public void payloadStoredCorrectly() {
        Message msg = new Message(MessageType.SHOT, "3,5");
        Assert.assertEquals(msg.payload(), "3,5");
    }

    /**
     * Проверяет, что при использовании одноаргументного конструктора полезная нагрузка равна пустой строке.
     */
    @Test
    public void defaultPayloadIsEmpty() {
        Message msg = new Message(MessageType.HELLO);
        Assert.assertEquals(msg.payload(), "");
    }

    /**
     * Проверяет, что передача null в качестве полезной нагрузки заменяется пустой строкой.
     */
    @Test
    public void nullPayloadDefaultsToEmpty() {
        Message msg = new Message(MessageType.HELLO, null);
        Assert.assertEquals(msg.payload(), "");
    }

    /**
     * Проверяет, что передача null в качестве типа бросает NullPointerException.
     */
    @Test(expectedExceptions = NullPointerException.class)
    public void nullTypeThrows() {
        new Message(null, "payload");
    }

    /**
     * Проверяет, что строковое представление сообщения содержит имя типа.
     */
    @Test
    public void toStringContainsTypeName() {
        Message msg = new Message(MessageType.HELLO);
        Assert.assertTrue(msg.toString().contains("HELLO"));
    }

    /**
     * Проверяет, что строковое представление сообщения содержит полезную нагрузку.
     */
    @Test
    public void toStringContainsPayload() {
        Message msg = new Message(MessageType.SHOT, "3,5");
        Assert.assertTrue(msg.toString().contains("3,5"));
    }

    /**
     * Проверяет, что двухаргументный конструктор корректно сохраняет тип GAME_END.
     */
    @Test
    public void twoArgConstructorTypeCorrect() {
        Message msg = new Message(MessageType.GAME_END, "done");
        Assert.assertEquals(msg.type(), MessageType.GAME_END);
    }

    /**
     * Проверяет, что двухаргументный конструктор корректно сохраняет полезную нагрузку.
     */
    @Test
    public void twoArgConstructorPayloadCorrect() {
        Message msg = new Message(MessageType.TURN, "YOU");
        Assert.assertEquals(msg.payload(), "YOU");
    }

    /**
     * Проверяет, что одноаргументный конструктор корректно сохраняет тип DISCONNECT.
     */
    @Test
    public void oneArgConstructorTypeCorrect() {
        Message msg = new Message(MessageType.DISCONNECT);
        Assert.assertEquals(msg.type(), MessageType.DISCONNECT);
    }
}
