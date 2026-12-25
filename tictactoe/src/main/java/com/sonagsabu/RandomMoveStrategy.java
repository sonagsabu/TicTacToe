package com.sonagsabu;

import java.util.List;
import java.util.Random;

public class RandomMoveStrategy implements MoveStrategy {

    private final Random random = new Random();

    // Select a random available position.
    @Override
    public Position chooseMove(Board board, char symbol) {

        List<Position> emptyPositions =
            board.getEmptyPositions();

        if (emptyPositions.isEmpty()) {
            throw new IllegalStateException(
                "No empty positions available."
            );
        }

        int index = random.nextInt(emptyPositions.size());

        return emptyPositions.get(index);
    }
}
