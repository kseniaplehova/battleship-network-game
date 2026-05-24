package com.example.battleship.model;


public enum GameState {

    WAITING_FOR_PLAYERS,   // сервер ждёт двух игроков
    PLACING_SHIPS,         // игроки размещают корабли
    PLAYER1_TURN,          // ход первого игрока
    PLAYER2_TURN,          // ход второго игрока
    FINISHED               // игра завершена
}
