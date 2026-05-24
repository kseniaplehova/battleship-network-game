package com.example.battleship.model;

import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Unit-тесты для перечисления {@link CellState}.
 * Проверяют корректность имён констант, их количества и порядковых значений.
 */
public class CellStateTest {

    /**
     * Проверяет, что константа EMPTY имеет имя "EMPTY".
     */
    @Test
    public void emptyNameIsEmpty() {
        Assert.assertEquals(CellState.EMPTY.name(), "EMPTY");
    }

    /**
     * Проверяет, что константа SHIP имеет имя "SHIP".
     */
    @Test
    public void shipNameIsShip() {
        Assert.assertEquals(CellState.SHIP.name(), "SHIP");
    }

    /**
     * Проверяет, что константа HIT имеет имя "HIT".
     */
    @Test
    public void hitNameIsHit() {
        Assert.assertEquals(CellState.HIT.name(), "HIT");
    }

    /**
     * Проверяет, что константа MISS имеет имя "MISS".
     */
    @Test
    public void missNameIsMiss() {
        Assert.assertEquals(CellState.MISS.name(), "MISS");
    }

    /**
     * Проверяет, что перечисление содержит ровно 4 константы.
     */
    @Test
    public void valuesCountIsFour() {
        Assert.assertEquals(CellState.values().length, 4);
    }

    /**
     * Проверяет, что метод valueOf возвращает константу EMPTY по строке "EMPTY".
     */
    @Test
    public void valueOfEmpty() {
        Assert.assertEquals(CellState.valueOf("EMPTY"), CellState.EMPTY);
    }

    /**
     * Проверяет, что метод valueOf возвращает константу SHIP по строке "SHIP".
     */
    @Test
    public void valueOfShip() {
        Assert.assertEquals(CellState.valueOf("SHIP"), CellState.SHIP);
    }

    /**
     * Проверяет, что порядковый номер константы EMPTY равен нулю.
     */
    @Test
    public void emptyOrdinalIsZero() {
        Assert.assertEquals(CellState.EMPTY.ordinal(), 0);
    }

    /**
     * Проверяет, что порядковый номер константы SHIP равен единице.
     */
    @Test
    public void shipOrdinalIsOne() {
        Assert.assertEquals(CellState.SHIP.ordinal(), 1);
    }
}
