package com.example.battleship.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.logging.Logger;

public final class Ship {

    private static final Logger LOG = Logger.getLogger(Ship.class.getName());

    private final ShipType type;
    private final List<Cell> cells;
    private final List<Cell> hits;

    public record Cell(int x, int y) {
        @Override
        public String toString() {
            return "(" + x + "," + y + ")";
        }
    }

    public Ship(ShipType type, int startX, int startY, int endX, int endY) {
        Objects.requireNonNull(type, "ShipType cannot be null");

        LOG.fine(() -> String.format(
                "Creating ship: type=%s, start=(%d,%d), end=(%d,%d)",
                type, startX, startY, endX, endY
        ));

        this.type = type;
        this.cells = computeCells(startX, startY, endX, endY);
        this.hits = new ArrayList<>();

        if (cells.size() != type.length()) {
            throw new IllegalArgumentException(
                    "Ship length mismatch: expected " + type.length() +
                            ", got " + cells.size()
            );
        }

        LOG.fine("Ship created successfully");
    }

    public List<Cell> cells() {
        return List.copyOf(cells);
    }

    public boolean contains(int x, int y) {
        return cells.contains(new Cell(x, y));
    }

    public void registerHit(int x, int y) {
        Cell hit = new Cell(x, y);

        if (!cells.contains(hit)) {
            throw new IllegalArgumentException(
                    "Cannot register hit: ship does not contain (" + x + "," + y + ")"
            );
        }

        if (!hits.contains(hit)) {
            hits.add(hit);
            LOG.fine(() -> "Hit registered at " + hit);
        }
    }

    public boolean isSunk() {
        return hits.size() == cells.size();
    }

    public ShipType type() {
        return type;
    }

    private List<Cell> computeCells(int x1, int y1, int x2, int y2) {
        List<Cell> result = new ArrayList<>();

        if (x1 == x2) {
            int start = Math.min(y1, y2);
            int end = Math.max(y1, y2);
            for (int y = start; y <= end; y++) {
                result.add(new Cell(x1, y));
            }
        } else if (y1 == y2) {
            int start = Math.min(x1, x2);
            int end = Math.max(x1, x2);
            for (int x = start; x <= end; x++) {
                result.add(new Cell(x, y1));
            }
        } else {
            throw new IllegalArgumentException(
                    "Ship must be placed horizontally or vertically"
            );
        }

        return result;
    }

    @Override
    public String toString() {
        return "Ship{" +
                "type=" + type +
                ", cells=" + cells +
                ", hits=" + hits +
                '}';
    }
}