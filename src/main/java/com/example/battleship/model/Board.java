package com.example.battleship.model;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.logging.Logger;

public final class Board {

    private static final Logger LOG = Logger.getLogger(Board.class.getName());

    public static final int SIZE = 10;

    private final CellState[][] cells;
    private final List<Ship> ships;

    public Board() {
        this.cells = new CellState[SIZE][SIZE];
        this.ships = new ArrayList<>();

        for (int y = 0; y < SIZE; y++) {
            Arrays.fill(cells[y], CellState.EMPTY);
        }

        LOG.fine("Board created: empty 10x10 grid");
    }

    public void placeShip(Ship ship) {
        LOG.fine(() -> "Placing ship: " + ship);

        validateShipPlacement(ship);

        for (var cell : ship.cells()) {
            cells[cell.y()][cell.x()] = CellState.SHIP;
        }

        ships.add(ship);

        LOG.fine("Ship placed successfully");
    }

    public ShotResult shoot(int x, int y) {
        LOG.fine(() -> "Shot at (" + x + ", " + y + ")");

        validateCoordinates(x, y);

        CellState state = cells[y][x];

        if (state == CellState.HIT || state == CellState.MISS) {
            return ShotResult.ALREADY;
        }

        if (state == CellState.EMPTY) {
            cells[y][x] = CellState.MISS;
            return ShotResult.MISS;
        }

        if (state == CellState.SHIP) {
            cells[y][x] = CellState.HIT;

            Ship hitShip = findShipAt(x, y);
            hitShip.registerHit(x, y);

            if (hitShip.isSunk()) {
                LOG.fine("Ship sunk!");
                return ShotResult.KILL;
            }

            return ShotResult.HIT;
        }

        throw new IllegalStateException("Unexpected cell state: " + state);
    }

    public boolean allShipsSunk() {
        return ships.stream().allMatch(Ship::isSunk);
    }

    private void validateShipPlacement(Ship ship) {
        for (var cell : ship.cells()) {
            validateCoordinates(cell.x(), cell.y());

            for (int dy = -1; dy <= 1; dy++) {
                for (int dx = -1; dx <= 1; dx++) {
                    int neighborX = cell.x() + dx;
                    int neighborY = cell.y() + dy;

                    if (neighborX >= 0 && neighborX < SIZE && neighborY >= 0 && neighborY < SIZE) {
                        if (cells[neighborY][neighborX] != CellState.EMPTY) {
                            throw new IllegalArgumentException(
                                    "Cannot place ship: collision zone at (" + neighborX + "," + neighborY + ")"
                            );
                        }
                    }
                }
            }
        }
    }

    private void validateCoordinates(int x, int y) {
        if (x < 0 || x >= SIZE || y < 0 || y >= SIZE) {
            throw new IllegalArgumentException(
                    "Coordinates out of bounds: (" + x + "," + y + ")"
            );
        }
    }

    private Ship findShipAt(int x, int y) {
        return ships.stream()
                .filter(s -> s.contains(x, y))
                .findFirst()
                .orElseThrow(() -> new IllegalStateException(
                        "Internal error: hit a ship that is not registered"
                ));
    }

    public CellState cellState(int x, int y) {
        validateCoordinates(x, y);
        return cells[y][x];
    }

    public List<Ship> ships() {
        return List.copyOf(ships);
    }
}