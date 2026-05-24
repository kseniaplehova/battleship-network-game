package com.example.battleship.model;

import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Unit-тесты для перечисления {@link ShotResult}.
 * Проверяют наличие всех результатов выстрела, их имена и порядковые номера.
 */
public class ShotResultTest {

    /**
     * Проверяет, что константа MISS имеет корректное имя.
     */
    @Test
    public void missExists() {
        Assert.assertEquals(ShotResult.MISS.name(), "MISS");
    }

    /**
     * Проверяет, что константа HIT имеет корректное имя.
     */
    @Test
    public void hitExists() {
        Assert.assertEquals(ShotResult.HIT.name(), "HIT");
    }

    /**
     * Проверяет, что константа KILL имеет корректное имя.
     */
    @Test
    public void killExists() {
        Assert.assertEquals(ShotResult.KILL.name(), "KILL");
    }

    /**
     * Проверяет, что константа ALREADY имеет корректное имя.
     */
    @Test
    public void alreadyExists() {
        Assert.assertEquals(ShotResult.ALREADY.name(), "ALREADY");
    }

    /**
     * Проверяет, что перечисление содержит ровно 4 результата.
     */
    @Test
    public void valuesCountIsFour() {
        Assert.assertEquals(ShotResult.values().length, 4);
    }

    /**
     * Проверяет, что метод valueOf возвращает MISS по строке "MISS".
     */
    @Test
    public void valueOfMiss() {
        Assert.assertEquals(ShotResult.valueOf("MISS"), ShotResult.MISS);
    }

    /**
     * Проверяет, что метод valueOf возвращает KILL по строке "KILL".
     */
    @Test
    public void valueOfKill() {
        Assert.assertEquals(ShotResult.valueOf("KILL"), ShotResult.KILL);
    }

    /**
     * Проверяет, что порядковый номер константы MISS равен нулю.
     */
    @Test
    public void missOrdinalIsZero() {
        Assert.assertEquals(ShotResult.MISS.ordinal(), 0);
    }
}
