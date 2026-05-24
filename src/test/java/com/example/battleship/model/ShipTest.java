package com.example.battleship.model;

import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Unit-тесты для класса {@link Ship}.
 * Проверяют создание корабля, его ячейки, регистрацию попаданий и граничные условия.
 */
public class ShipTest {

    /**
     * Проверяет, что метод type() возвращает тип, переданный в конструктор.
     */
    @Test
    public void typeReturnedCorrectly() {
        Ship ship = new Ship(ShipType.THREE_DECK, 0, 0, 2, 0);
        Assert.assertEquals(ship.type(), ShipType.THREE_DECK);
    }

    /**
     * Проверяет, что горизонтальный трёхпалубный корабль содержит 3 ячейки.
     */
    @Test
    public void horizontalShipHasCorrectCellCount() {
        Ship ship = new Ship(ShipType.THREE_DECK, 0, 0, 2, 0);
        Assert.assertEquals(ship.cells().size(), 3);
    }

    /**
     * Проверяет, что вертикальный трёхпалубный корабль содержит 3 ячейки.
     */
    @Test
    public void verticalShipHasCorrectCellCount() {
        Ship ship = new Ship(ShipType.THREE_DECK, 0, 0, 0, 2);
        Assert.assertEquals(ship.cells().size(), 3);
    }

    /**
     * Проверяет, что однопалубный корабль содержит ровно 1 ячейку.
     */
    @Test
    public void oneDeckShipHasOneCell() {
        Ship ship = new Ship(ShipType.ONE_DECK, 5, 5, 5, 5);
        Assert.assertEquals(ship.cells().size(), 1);
    }

    /**
     * Проверяет, что метод contains возвращает true для занятой ячейки.
     */
    @Test
    public void containsOccupiedCell() {
        Ship ship = new Ship(ShipType.TWO_DECK, 0, 0, 1, 0);
        Assert.assertTrue(ship.contains(1, 0));
    }

    /**
     * Проверяет, что метод contains возвращает true для первой ячейки корабля.
     */
    @Test
    public void containsFirstCell() {
        Ship ship = new Ship(ShipType.TWO_DECK, 3, 3, 4, 3);
        Assert.assertTrue(ship.contains(3, 3));
    }

    /**
     * Проверяет, что метод contains возвращает false для координат вне корабля.
     */
    @Test
    public void doesNotContainUnoccupiedCell() {
        Ship ship = new Ship(ShipType.TWO_DECK, 0, 0, 1, 0);
        Assert.assertFalse(ship.contains(5, 5));
    }

    /**
     * Проверяет, что новый корабль не является потопленным.
     */
    @Test
    public void notSunkInitially() {
        Ship ship = new Ship(ShipType.ONE_DECK, 0, 0, 0, 0);
        Assert.assertFalse(ship.isSunk());
    }

    /**
     * Проверяет, что однопалубный корабль считается потопленным после одного попадания.
     */
    @Test
    public void sunkAfterAllHits() {
        Ship ship = new Ship(ShipType.ONE_DECK, 0, 0, 0, 0);
        ship.registerHit(0, 0);
        Assert.assertTrue(ship.isSunk());
    }

    /**
     * Проверяет, что двухпалубный корабль не считается потопленным после одного из двух попаданий.
     */
    @Test
    public void notSunkAfterPartialHit() {
        Ship ship = new Ship(ShipType.TWO_DECK, 0, 0, 1, 0);
        ship.registerHit(0, 0);
        Assert.assertFalse(ship.isSunk());
    }

    /**
     * Проверяет, что список ячеек корабля является неизменяемым.
     */
    @Test
    public void cellsListIsImmutable() {
        Ship ship = new Ship(ShipType.ONE_DECK, 0, 0, 0, 0);
        Assert.assertThrows(UnsupportedOperationException.class,
                () -> ship.cells().add(new Ship.Cell(1, 1)));
    }

    /**
     * Проверяет, что передача null в качестве типа корабля бросает NullPointerException.
     */
    @Test(expectedExceptions = NullPointerException.class)
    public void nullTypeThrowsNullPointer() {
        new Ship(null, 0, 0, 0, 0);
    }

    /**
     * Проверяет, что диагональное размещение корабля бросает IllegalArgumentException.
     */
    @Test(expectedExceptions = IllegalArgumentException.class)
    public void diagonalPlacementThrows() {
        new Ship(ShipType.TWO_DECK, 0, 0, 1, 1);
    }

    /**
     * Проверяет, что несоответствие длины ячеек типу корабля бросает IllegalArgumentException.
     */
    @Test(expectedExceptions = IllegalArgumentException.class)
    public void lengthMismatchThrows() {
        new Ship(ShipType.THREE_DECK, 0, 0, 1, 0);
    }

    /**
     * Проверяет, что регистрация попадания в несуществующую ячейку бросает IllegalArgumentException.
     */
    @Test(expectedExceptions = IllegalArgumentException.class)
    public void registerHitOutsideShipThrows() {
        Ship ship = new Ship(ShipType.ONE_DECK, 0, 0, 0, 0);
        ship.registerHit(5, 5);
    }

    /**
     * Проверяет, что строковое представление корабля содержит имя его типа.
     */
    @Test
    public void toStringContainsType() {
        Ship ship = new Ship(ShipType.ONE_DECK, 0, 0, 0, 0);
        Assert.assertTrue(ship.toString().contains("ONE_DECK"));
    }

    /**
     * Проверяет, что четырёхпалубный корабль содержит ровно 4 ячейки.
     */
    @Test
    public void fourDeckShipHasFourCells() {
        Ship ship = new Ship(ShipType.FOUR_DECK, 0, 0, 3, 0);
        Assert.assertEquals(ship.cells().size(), 4);
    }
}
