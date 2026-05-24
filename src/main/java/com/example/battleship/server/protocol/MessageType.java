package com.example.battleship.server.protocol;

public enum MessageType {

    HELLO,
    ERROR,
    DISCONNECT,

    WAITING,
    GAME_START,

    PLACE_SHIP,
    SHIPS_READY,

    SHOT,
    SHOT_RESULT,
    ENEMY_SHOT,
    TURN,

    GAME_END
}