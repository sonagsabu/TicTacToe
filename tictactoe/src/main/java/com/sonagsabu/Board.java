package com.sonagsabu;

import java.util.ArrayList;
import java.util.List;

public class Board {

    private final char[][] grid;

    // Initialize an empty 3x3 board.
    public Board() {
        grid = new char[3][3];
        initialize();
    }

    // Reset every cell to empty.
    public void initialize() {
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                grid[row][col] = ' ';
            }
        }
    }

    // Check whether a position is empty.
    public boolean isEmpty(Position position) {
        int row = position.getRow();
        int col = position.getColumn();

        return isValidPosition(position) && grid[row][col] == ' ';
    }

    // Check whether a position is within the board.
    public boolean isValidPosition(Position position) {
        return position.getRow() >= 0 &&
               position.getRow() < 3 &&
               position.getColumn() >= 0 &&
               position.getColumn() < 3;
    }

    // Place a marker if the position is valid and empty.
    public boolean placeMarker(Position position, char marker) {
        if (!isValidPosition(position) || !isEmpty(position)) {
            return false;
        }

        grid[position.getRow()][position.getColumn()] = marker;
        return true;
    }

    // Return the marker at a given position.
    public char getCell(Position position) {
        if (!isValidPosition(position)) {
            throw new IllegalArgumentException("Invalid position.");
        }

        return grid[position.getRow()][position.getColumn()];
    }

    // Display the board.
    public void display() {
        System.out.println();

        for (int row = 0; row < 3; row++) {
            System.out.println(
                " " + grid[row][0] + " | " +
                grid[row][1] + " | " +
                grid[row][2]
            );

            if (row < 2) {
                System.out.println("---+---+---");
            }
        }

        System.out.println();
    }

    // Check all horizontal, vertical, and diagonal winning lines.
    public boolean hasWinner(char marker) {

        // Check rows and columns.
        for (int i = 0; i < 3; i++) {

            if (grid[i][0] == marker &&
                grid[i][1] == marker &&
                grid[i][2] == marker) {
                return true;
            }

            if (grid[0][i] == marker &&
                grid[1][i] == marker &&
                grid[2][i] == marker) {
                return true;
            }
        }

        // Check diagonals.
        if (grid[0][0] == marker &&
            grid[1][1] == marker &&
            grid[2][2] == marker) {
            return true;
        }

        if (grid[0][2] == marker &&
            grid[1][1] == marker &&
            grid[2][0] == marker) {
            return true;
        }

        return false;
    }

    // Check whether every cell is occupied.
    public boolean isFull() {
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                if (grid[row][col] == ' ') {
                    return false;
                }
            }
        }

        return true;
    }

    // Return all currently empty positions.
    public List<Position> getEmptyPositions() {

        List<Position> emptyPositions = new ArrayList<>();

        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {

                if (grid[row][col] == ' ') {
                    emptyPositions.add(new Position(row, col));
                }
            }
        }

        return emptyPositions;
    }
}
