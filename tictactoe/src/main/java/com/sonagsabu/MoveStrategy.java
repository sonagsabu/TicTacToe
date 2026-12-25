package com.sonagsabu;

public interface MoveStrategy {

    Position chooseMove(Board board, char symbol);
}
