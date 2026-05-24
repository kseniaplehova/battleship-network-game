package com.example.battleship.server.protocol;

import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Unit-тесты для класса {@link ProtocolCodec}.
 * Проверяют кодирование и декодирование сообщений протокола, граничные условия и симметричность операций.
 */
public class ProtocolCodecTest {

    /**
     * Проверяет, что сообщение без полезной нагрузки кодируется только именем типа.
     */
    @Test
    public void encodeMessageWithoutPayload() {
        Assert.assertEquals(ProtocolCodec.encode(new Message(MessageType.HELLO)), "HELLO");
    }

    /**
     * Проверяет, что сообщение с полезной нагрузкой кодируется в формате "ТИП:НАГРУЗКА".
     */
    @Test
    public void encodeMessageWithPayload() {
        Assert.assertEquals(ProtocolCodec.encode(new Message(MessageType.SHOT, "3,5")), "SHOT:3,5");
    }

    /**
     * Проверяет, что сообщение TURN с нагрузкой кодируется корректно.
     */
    @Test
    public void encodeMessageWithTurnPayload() {
        Assert.assertEquals(ProtocolCodec.encode(new Message(MessageType.TURN, "YOU")), "TURN:YOU");
    }

    /**
     * Проверяет, что передача null в encode бросает IllegalArgumentException.
     */
    @Test(expectedExceptions = IllegalArgumentException.class)
    public void encodeNullMessageThrows() {
        ProtocolCodec.encode(null);
    }

    /**
     * Проверяет, что строка без разделителя декодируется в сообщение с корректным типом.
     */
    @Test
    public void decodeTypeOnlyMessage() {
        Assert.assertEquals(ProtocolCodec.decode("HELLO").type(), MessageType.HELLO);
    }

    /**
     * Проверяет, что строка "SHOT:3,5" декодируется с корректной полезной нагрузкой.
     */
    @Test
    public void decodeMessagePayload() {
        Assert.assertEquals(ProtocolCodec.decode("SHOT:3,5").payload(), "3,5");
    }

    /**
     * Проверяет, что строка "SHOT:3,5" декодируется с корректным типом.
     */
    @Test
    public void decodeMessageType() {
        Assert.assertEquals(ProtocolCodec.decode("SHOT:3,5").type(), MessageType.SHOT);
    }

    /**
     * Проверяет, что передача null в decode бросает IllegalArgumentException.
     */
    @Test(expectedExceptions = IllegalArgumentException.class)
    public void decodeNullThrows() {
        ProtocolCodec.decode(null);
    }

    /**
     * Проверяет, что передача пустой строки в decode бросает IllegalArgumentException.
     */
    @Test(expectedExceptions = IllegalArgumentException.class)
    public void decodeBlankThrows() {
        ProtocolCodec.decode("   ");
    }

    /**
     * Проверяет, что передача неизвестного типа в decode бросает IllegalArgumentException.
     */
    @Test(expectedExceptions = IllegalArgumentException.class)
    public void decodeUnknownTypeThrows() {
        ProtocolCodec.decode("UNKNOWN_TYPE");
    }

    /**
     * Проверяет, что декодирование строки без разделителя возвращает сообщение с пустой нагрузкой.
     */
    @Test
    public void decodeTypeOnlyMessageHasEmptyPayload() {
        Assert.assertEquals(ProtocolCodec.decode("HELLO").payload(), "");
    }

    /**
     * Проверяет симметричность кодирования и декодирования: полезная нагрузка сохраняется.
     */
    @Test
    public void encodeDecodeRoundTripPayload() {
        Message original = new Message(MessageType.TURN, "YOU");
        Assert.assertEquals(ProtocolCodec.decode(ProtocolCodec.encode(original)).payload(), original.payload());
    }

    /**
     * Проверяет симметричность кодирования и декодирования: тип сообщения сохраняется.
     */
    @Test
    public void encodeDecodeRoundTripType() {
        Message original = new Message(MessageType.GAME_END, "WIN");
        Assert.assertEquals(ProtocolCodec.decode(ProtocolCodec.encode(original)).type(), original.type());
    }
}
