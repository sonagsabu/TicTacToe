package com.sonagsabu;

public abstract class Player {

    private final String name;
    private final char symbol;

    // Initialize player information.
    public Player(String name, char symbol) {
        this.name = name;
        this.symbol = symbol;
    }

    // Return the player's name.
    public String getName() {
        return name;
    }

    // Return the player's symbol.
    public char getSymbol() {
        return symbol;
    }

    // Select the player's next move.
    public abstract Position chooseMove(Board board);
}

