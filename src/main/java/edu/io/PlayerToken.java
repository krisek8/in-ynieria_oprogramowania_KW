package edu.io;

import edu.io.token.EmptyToken;
import edu.io.token.Label;
import edu.io.token.Token;

import java.util.Random;

public class PlayerToken extends Token {
    public enum Move {
        LEFT, RIGHT, UP, DOWN
    }

    private static final Random RANDOM = new Random();

    private final Board board;
    private Board.Coords coords;

    public PlayerToken(Board board) {
        super(Label.PLAYER_TOKEN_LABEL);
        this.board = board;
        int col = RANDOM.nextInt(board.size());
        int row = RANDOM.nextInt(board.size());
        this.coords = new Board.Coords(col, row);
        board.placeToken(col, row, this);
    }

    public Board.Coords pos() {
        return coords;
    }

    public void move(Move dir) {
        int nextCol = coords.col();
        int nextRow = coords.row();

        switch (dir) {
            case LEFT -> nextCol--;
            case RIGHT -> nextCol++;
            case UP -> nextRow--;
            case DOWN -> nextRow++;
        }

        if (nextCol < 0 || nextCol >= board.size() || nextRow < 0 || nextRow >= board.size()) {
            throw new IllegalArgumentException("Move out of board bounds");
        }

        board.placeToken(coords.col(), coords.row(), new EmptyToken());
        coords = new Board.Coords(nextCol, nextRow);
        board.placeToken(nextCol, nextRow, this);
    }
}