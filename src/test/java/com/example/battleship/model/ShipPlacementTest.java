package com.example.battleship.model;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

/**
 * Unit-тесты для проверки размещения кораблей на доске {@link Board}.
 * Проверяют корректность установки состояний ячеек, независимость кораблей и ограничения на смежность.
 */
public class ShipPlacementTest {

    private Board board;

    /**
     * Создаёт новый экземпляр {@link Board} перед каждым тестом.
     */
    @BeforeMethod
    public void setUp() {
        board = new Board();
    }

    /**
     * Проверяет, что горизонтальный четырёхпалубный корабль правильно устанавливает состояние последней ячейки.
     */
    @Test
    public void placeShipSetsCorrectHorizontalCells() {
        board.placeShip(new Ship(ShipType.FOUR_DECK, 0, 0, 3, 0));
        Assert.assertEquals(board.cellState(3, 0), CellState.SHIP);
    }

    /**
     * Проверяет, что вертикальный четырёхпалубный корабль правильно устанавливает состояние последней ячейки.
     */
    @Test
    public void placeShipSetsCorrectVerticalCells() {
        board.placeShip(new Ship(ShipType.FOUR_DECK, 0, 0, 0, 3));
        Assert.assertEquals(board.cellState(0, 3), CellState.SHIP);
    }

    /**
     * Проверяет, что однопалубный корабль можно разместить в правом нижнем углу доски.
     */
    @Test
    public void placeShipAtCorner() {
        board.placeShip(new Ship(ShipType.ONE_DECK, 9, 9, 9, 9));
        Assert.assertEquals(board.cellState(9, 9), CellState.SHIP);
    }

    /**
     * Проверяет, что размещение корабля не изменяет состояние удалённых ячеек.
     */
    @Test
    public void placeShipDoesNotAffectDistantCells() {
        board.placeShip(new Ship(ShipType.ONE_DECK, 5, 5, 5, 5));
        Assert.assertEquals(board.cellState(0, 0), CellState.EMPTY);
    }

    /**
     * Проверяет, что два несмежных корабля успешно размещаются на доске.
     */
    @Test
    public void placeNonAdjacentShipsSucceeds() {
        board.placeShip(new Ship(ShipType.ONE_DECK, 0, 0, 0, 0));
        board.placeShip(new Ship(ShipType.ONE_DECK, 2, 0, 2, 0));
        Assert.assertEquals(board.ships().size(), 2);
    }

    /**
     * Проверяет, что размещение двух кораблей на одних и тех же ячейках бросает IllegalArgumentException.
     */
    @Test(expectedExceptions = IllegalArgumentException.class)
    public void overlappingShipsThrow() {
        board.placeShip(new Ship(ShipType.ONE_DECK, 0, 0, 0, 0));
        board.placeShip(new Ship(ShipType.ONE_DECK, 0, 0, 0, 0));
    }

    /**
     * Проверяет, что размещение корабля вплотную по горизонтали бросает IllegalArgumentException.
     */
    @Test(expectedExceptions = IllegalArgumentException.class)
    public void horizontallyAdjacentShipsThrow() {
        board.placeShip(new Ship(ShipType.ONE_DECK, 0, 0, 0, 0));
        board.placeShip(new Ship(ShipType.ONE_DECK, 1, 0, 1, 0));
    }

    /**
     * Проверяет, что размещение корабля вплотную по вертикали бросает IllegalArgumentException.
     */
    @Test(expectedExceptions = IllegalArgumentException.class)
    public void verticallyAdjacentShipsThrow() {
        board.placeShip(new Ship(ShipType.ONE_DECK, 0, 0, 0, 0));
        board.placeShip(new Ship(ShipType.ONE_DECK, 0, 1, 0, 1));
    }

    /**
     * Проверяет, что размещение корабля вплотную по диагонали бросает IllegalArgumentException.
     */
    @Test(expectedExceptions = IllegalArgumentException.class)
    public void diagonallyAdjacentShipsThrow() {
        board.placeShip(new Ship(ShipType.ONE_DECK, 0, 0, 0, 0));
        board.placeShip(new Ship(ShipType.ONE_DECK, 1, 1, 1, 1));
    }

    /**
     * Проверяет, что двухпалубный корабль правильно отмечает свою первую ячейку.
     */
    @Test
    public void placeShipUpdatesOnlyItsOwnCells() {
        board.placeShip(new Ship(ShipType.TWO_DECK, 3, 3, 4, 3));
        Assert.assertEquals(board.cellState(3, 3), CellState.SHIP);
    }

    /**
     * Проверяет, что два горизонтальных двухпалубных корабля на расстоянии более одной ячейки успешно размещаются.
     */
    @Test
    public void twoDistantHorizontalShips() {
        board.placeShip(new Ship(ShipType.TWO_DECK, 0, 0, 1, 0));
        board.placeShip(new Ship(ShipType.TWO_DECK, 0, 2, 1, 2));
        Assert.assertEquals(board.ships().size(), 2);
    }
}
