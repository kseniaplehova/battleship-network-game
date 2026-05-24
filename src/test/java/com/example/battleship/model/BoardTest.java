package com.example.battleship.model;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

/**
 * Unit-тесты для класса {@link Board}.
 * Проверяют начальное состояние доски, размещение кораблей, стрельбу и граничные условия.
 */
public class BoardTest {

    private Board board;

    /**
     * Создаёт новый экземпляр {@link Board} перед каждым тестом.
     */
    @BeforeMethod
    public void setUp() {
        board = new Board();
    }

    /**
     * Проверяет, что константа SIZE равна 10.
     */
    @Test
    public void boardSizeConstantIsTen() {
        Assert.assertEquals(Board.SIZE, 10);
    }

    /**
     * Проверяет, что начальное состояние ячейки (0,0) равно EMPTY.
     */
    @Test
    public void initialCellStateIsEmpty() {
        Assert.assertEquals(board.cellState(0, 0), CellState.EMPTY);
    }

    /**
     * Проверяет, что начальное состояние угловой ячейки (9,9) равно EMPTY.
     */
    @Test
    public void cornerCellStateIsEmpty() {
        Assert.assertEquals(board.cellState(9, 9), CellState.EMPTY);
    }

    /**
     * Проверяет, что список кораблей на новой доске пуст.
     */
    @Test
    public void initialShipsListIsEmpty() {
        Assert.assertTrue(board.ships().isEmpty());
    }

    /**
     * Проверяет, что после размещения корабля соответствующая ячейка переходит в состояние SHIP.
     */
    @Test
    public void placeShipSetsCellToShip() {
        board.placeShip(new Ship(ShipType.ONE_DECK, 5, 5, 5, 5));
        Assert.assertEquals(board.cellState(5, 5), CellState.SHIP);
    }

    /**
     * Проверяет, что после размещения одного корабля список кораблей содержит 1 элемент.
     */
    @Test
    public void placeShipAddsToList() {
        board.placeShip(new Ship(ShipType.ONE_DECK, 0, 0, 0, 0));
        Assert.assertEquals(board.ships().size(), 1);
    }

    /**
     * Проверяет, что размещение двух кораблей без пересечений увеличивает счётчик до 2.
     */
    @Test
    public void placeMultipleShipsIncreasesCount() {
        board.placeShip(new Ship(ShipType.ONE_DECK, 0, 0, 0, 0));
        board.placeShip(new Ship(ShipType.ONE_DECK, 2, 0, 2, 0));
        Assert.assertEquals(board.ships().size(), 2);
    }

    /**
     * Проверяет, что выстрел по пустой клетке возвращает результат MISS.
     */
    @Test
    public void shootEmptyCellReturnsMiss() {
        Assert.assertEquals(board.shoot(0, 0), ShotResult.MISS);
    }

    /**
     * Проверяет, что после промаха ячейка переходит в состояние MISS.
     */
    @Test
    public void shootEmptyCellSetsMissState() {
        board.shoot(0, 0);
        Assert.assertEquals(board.cellState(0, 0), CellState.MISS);
    }

    /**
     * Проверяет, что выстрел по частично занятой ячейке двухпалубного корабля возвращает HIT.
     */
    @Test
    public void shootShipCellReturnsHit() {
        board.placeShip(new Ship(ShipType.TWO_DECK, 0, 0, 1, 0));
        Assert.assertEquals(board.shoot(0, 0), ShotResult.HIT);
    }

    /**
     * Проверяет, что после попадания ячейка переходит в состояние HIT.
     */
    @Test
    public void shootShipCellSetsHitState() {
        board.placeShip(new Ship(ShipType.TWO_DECK, 0, 0, 1, 0));
        board.shoot(0, 0);
        Assert.assertEquals(board.cellState(0, 0), CellState.HIT);
    }

    /**
     * Проверяет, что выстрел по однопалубному кораблю сразу возвращает KILL.
     */
    @Test
    public void shootOneDeckShipReturnsKill() {
        board.placeShip(new Ship(ShipType.ONE_DECK, 0, 0, 0, 0));
        Assert.assertEquals(board.shoot(0, 0), ShotResult.KILL);
    }

    /**
     * Проверяет, что повторный выстрел по уже простреленной пустой клетке возвращает ALREADY.
     */
    @Test
    public void shootAlreadyShotCellReturnsAlready() {
        board.shoot(0, 0);
        Assert.assertEquals(board.shoot(0, 0), ShotResult.ALREADY);
    }

    /**
     * Проверяет, что повторный выстрел по уже поражённой ячейке корабля возвращает ALREADY.
     */
    @Test
    public void shootAlreadyHitShipReturnsAlready() {
        board.placeShip(new Ship(ShipType.TWO_DECK, 0, 0, 1, 0));
        board.shoot(0, 0);
        Assert.assertEquals(board.shoot(0, 0), ShotResult.ALREADY);
    }

    /**
     * Проверяет, что allShipsSunk возвращает false, пока не все корабли потоплены.
     */
    @Test
    public void allShipsSunkFalseWhenShipNotSunk() {
        board.placeShip(new Ship(ShipType.ONE_DECK, 0, 0, 0, 0));
        Assert.assertFalse(board.allShipsSunk());
    }

    /**
     * Проверяет, что allShipsSunk возвращает true после потопления всех кораблей.
     */
    @Test
    public void allShipsSunkTrueAfterSinking() {
        board.placeShip(new Ship(ShipType.ONE_DECK, 0, 0, 0, 0));
        board.shoot(0, 0);
        Assert.assertTrue(board.allShipsSunk());
    }

    /**
     * Проверяет, что выстрел с отрицательной координатой X бросает IllegalArgumentException.
     */
    @Test(expectedExceptions = IllegalArgumentException.class)
    public void shootNegativeXThrows() {
        board.shoot(-1, 0);
    }

    /**
     * Проверяет, что выстрел с координатой X, равной SIZE, бросает IllegalArgumentException.
     */
    @Test(expectedExceptions = IllegalArgumentException.class)
    public void shootOutOfBoundsXThrows() {
        board.shoot(10, 0);
    }

    /**
     * Проверяет, что выстрел с координатой Y, равной SIZE, бросает IllegalArgumentException.
     */
    @Test(expectedExceptions = IllegalArgumentException.class)
    public void shootOutOfBoundsYThrows() {
        board.shoot(0, 10);
    }

    /**
     * Проверяет, что запрос состояния ячейки с координатой X вне границ бросает IllegalArgumentException.
     */
    @Test(expectedExceptions = IllegalArgumentException.class)
    public void cellStateOutOfBoundsThrows() {
        board.cellState(10, 0);
    }

    /**
     * Проверяет, что список кораблей, возвращаемый методом ships(), является неизменяемым.
     */
    @Test
    public void shipsListIsImmutable() {
        Assert.assertThrows(UnsupportedOperationException.class,
                () -> board.ships().add(new Ship(ShipType.ONE_DECK, 0, 0, 0, 0)));
    }
}
