package com.sonagsabu;

public class Game {

    private Board board;
    private Player player1;
    private Player player2;
    private Player currentPlayer;

    // Initialize the game.
    public Game(Player player1, Player player2) {
        this.player1 = player1;
        this.player2 = player2;

        board = new Board();
        currentPlayer = player1;
    }

    // Return the current board.
    public Board getBoard() {
        return board;
    }

    // Return the current player.
    public Player getCurrentPlayer() {
        return currentPlayer;
    }

    // Switch between players.
    public void switchTurn() {
        currentPlayer =
            (currentPlayer == player1) ? player2 : player1;
    }

    // Run the game until the board is full.
    public void play() {

        while (!board.isFull()) {

            board.display();

            Position move = currentPlayer.chooseMove(board);

            board.placeMarker(move, currentPlayer.getSymbol());

            switchTurn();
        }

        board.display();
        System.out.println("The board is full!");
    }
}
