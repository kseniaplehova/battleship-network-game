package com.example.battleship.model;

public enum ShipType {

    FOUR_DECK(4),
    THREE_DECK(3),
    TWO_DECK(2),
    ONE_DECK(1);

    private final int length;

    ShipType(int length) {
        this.length = length;
    }

    public int length() {
        return length;
    }

    @Override
    public String toString() {
        return name() + "(" + length + ")";
    }
}