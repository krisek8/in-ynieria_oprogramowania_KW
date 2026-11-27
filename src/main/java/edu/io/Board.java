package edu.io;

import edu.io.token.EmptyToken;
import edu.io.token.Token;

import java.util.Random;
import java.util.stream.IntStream;

public class Board {
    public record Coords(int col, int row) {}

    private final int size = 10;
    private final Token[][] grid;
    private final Random random = new Random();

    public Board() {
        grid = new Token[size][size];
        clean();
    }

    public int size() {
        return size;
    }

    public void placeToken(int col, int row, Token token) {
        grid[col][row] = token;
    }

    public Token peekToken(int col, int row) {
        return grid[col][row];
    }

    public void clean() {
        IntStream.range(0, size).forEach(row ->
                IntStream.range(0, size).forEach(col ->
                        grid[col][row] = new EmptyToken()));
    }

    public void display() {
        IntStream.range(0, size).forEach(row -> {
            IntStream.range(0, size).forEach(col ->
                    System.out.print(grid[col][row].label() + " "));
            System.out.println();
        });
    }

    public Coords placeForPlayer() {
        int col = random.nextInt(size);
        int row = random.nextInt(size);
        placeToken(col, row, new PlayerToken(this));
        return new Coords(col, row);
    }
}