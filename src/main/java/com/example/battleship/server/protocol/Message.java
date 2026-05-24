package com.example.battleship.server.protocol;

import java.util.Objects;

public final class Message {

    private final MessageType type;
    private final String payload;

    public Message(MessageType type, String payload) {
        this.type = Objects.requireNonNull(type, "MessageType cannot be null");
        this.payload = payload == null ? "" : payload;
    }

    public Message(MessageType type) {
        this(type, "");
    }

    public MessageType type() {
        return type;
    }

    public String payload() {
        return payload;
    }

    @Override
    public String toString() {
        return "Message{" +
                "type=" + type +
                ", payload='" + payload + '\'' +
                '}';
    }
}