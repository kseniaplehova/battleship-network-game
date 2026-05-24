package com.example.battleship.model;


public enum ShotResult {

    MISS,       // выстрел мимо
    HIT,        // попадание по кораблю
    KILL,       // корабль полностью уничтожен
    ALREADY     // по этой клетке уже стреляли
}
