package com.sonagsabu;

import java.util.Scanner;

public class HumanPlayer extends Player {

    private final Scanner scanner;

    // Initialize a human player.
    public HumanPlayer(String name, char symbol, Scanner scanner) {
        super(name, symbol);
        this.scanner = scanner;
    }

    // Ask the human player to select a valid move.
    @Override
    public Position chooseMove(Board board) {

        while (true) {

            System.out.print(
                getName() + " (" + getSymbol() +
                "), enter row and column (1-3): "
            );

            String input = scanner.nextLine().trim();

            String[] parts = input.split("[,\\s]+");

            if (parts.length != 2) {
                System.out.println(
                    "Invalid input. Enter two numbers."
                );
                continue;
            }

            try {
                int row = Integer.parseInt(parts[0]) - 1;
                int col = Integer.parseInt(parts[1]) - 1;

                Position position = new Position(row, col);

                if (!board.isValidPosition(position)) {
                    System.out.println(
                        "Position must be between 1 and 3."
                    );
                    continue;
                }

                if (!board.isEmpty(position)) {
                    System.out.println(
                        "That position is already occupied."
                    );
                    continue;
                }

                return position;

            } catch (NumberFormatException e) {
                System.out.println(
                    "Invalid input. Please enter numbers."
                );
            }
        }
    }
}