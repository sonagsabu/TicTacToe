package com.sonagsabu;

public class Position {

    private final int row;
    private final int column;

    // Create a position on the board.
    public Position(int row, int column) {
        this.row = row;
        this.column = column;
    }

    // Return the row index.
    public int getRow() {
        return row;
    }

    // Return the column index.
    public int getColumn() {
        return column;
    }
}

