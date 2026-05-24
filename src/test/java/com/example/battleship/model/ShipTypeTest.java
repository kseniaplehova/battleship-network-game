package com.example.battleship.model;

import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Unit-тесты для перечисления {@link ShipType}.
 * Проверяют длину каждого типа корабля, строковое представление и количество констант.
 */
public class ShipTypeTest {

    /**
     * Проверяет, что четырёхпалубный корабль имеет длину 4.
     */
    @Test
    public void fourDeckLengthIsFour() {
        Assert.assertEquals(ShipType.FOUR_DECK.length(), 4);
    }

    /**
     * Проверяет, что трёхпалубный корабль имеет длину 3.
     */
    @Test
    public void threeDeckLengthIsThree() {
        Assert.assertEquals(ShipType.THREE_DECK.length(), 3);
    }

    /**
     * Проверяет, что двухпалубный корабль имеет длину 2.
     */
    @Test
    public void twoDeckLengthIsTwo() {
        Assert.assertEquals(ShipType.TWO_DECK.length(), 2);
    }

    /**
     * Проверяет, что однопалубный корабль имеет длину 1.
     */
    @Test
    public void oneDeckLengthIsOne() {
        Assert.assertEquals(ShipType.ONE_DECK.length(), 1);
    }

    /**
     * Проверяет, что перечисление содержит ровно 4 типа кораблей.
     */
    @Test
    public void valuesCountIsFour() {
        Assert.assertEquals(ShipType.values().length, 4);
    }

    /**
     * Проверяет, что строковое представление FOUR_DECK содержит цифру 4.
     */
    @Test
    public void toStringContainsLength() {
        Assert.assertTrue(ShipType.FOUR_DECK.toString().contains("4"));
    }

    /**
     * Проверяет, что строковое представление THREE_DECK содержит имя константы.
     */
    @Test
    public void toStringContainsName() {
        Assert.assertTrue(ShipType.THREE_DECK.toString().contains("THREE_DECK"));
    }

    /**
     * Проверяет, что метод valueOf возвращает FOUR_DECK по строке "FOUR_DECK".
     */
    @Test
    public void valueOfFourDeck() {
        Assert.assertEquals(ShipType.valueOf("FOUR_DECK"), ShipType.FOUR_DECK);
    }

    /**
     * Проверяет, что строковое представление ONE_DECK содержит цифру 1.
     */
    @Test
    public void oneDeckToStringContainsOne() {
        Assert.assertTrue(ShipType.ONE_DECK.toString().contains("1"));
    }
}
