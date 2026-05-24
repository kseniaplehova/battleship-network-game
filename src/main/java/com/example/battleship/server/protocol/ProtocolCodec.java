package com.example.battleship.server.protocol;

import java.util.logging.Logger;

/**
 * Кодировщик и декодировщик строкового протокола.
 *
 * <p>Формат сообщений:
 * TYPE
 * TYPE:payload
 *
 * <p>Payload всегда строка (никогда null).
 */
public final class ProtocolCodec {

    private static final Logger LOG = Logger.getLogger(ProtocolCodec.class.getName());
    private static final String SEPARATOR = ":";

    private ProtocolCodec() {
        // утилитарный класс
    }

    /**
     * Кодирует объект Message в строку протокола.
     *
     * @param message сообщение
     * @return строка вида "TYPE" или "TYPE:payload"
     */
    public static String encode(Message message) {
        if (message == null) {
            throw new IllegalArgumentException("Cannot encode null message");
        }

        String type = message.type().name();
        String payload = message.payload();

        if (payload == null || payload.isEmpty()) {
            return type;
        }

        return type + SEPARATOR + payload;
    }

    /**
     * Декодирует строку протокола в объект Message.
     *
     * @param raw строка протокола
     * @return объект Message
     * @throws IllegalArgumentException если формат некорректен
     */
    public static Message decode(String raw) {
        if (raw == null || raw.isBlank()) {
            throw new IllegalArgumentException("Cannot decode empty message");
        }

        raw = raw.trim();

        int sepIndex = raw.indexOf(SEPARATOR);

        String typePart;
        String payloadPart = "";

        if (sepIndex < 0) {
            // сообщение без payload
            typePart = raw;
        } else {
            typePart = raw.substring(0, sepIndex).trim();
            payloadPart = raw.substring(sepIndex + 1).trim();
        }

        MessageType type;
        try {
            type = MessageType.valueOf(typePart);
        } catch (IllegalArgumentException ex) {
            LOG.warning("Unknown message type: " + typePart);
            throw new IllegalArgumentException("Unknown message type: " + typePart);
        }

        return new Message(type, payloadPart);
    }
}
