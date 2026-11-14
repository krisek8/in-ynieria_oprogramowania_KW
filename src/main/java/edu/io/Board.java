package edu.io;

import java.util.stream.IntStream;

public class Board {
    public int size = 10;
    private final Token[][] grid;

    public Board() {
        grid = new Token[size][size];
        clean();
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
                        grid[col][row] = new Token("・")));
    }

    public void display() {
        IntStream.range(0, size).forEach(row ->
                IntStream.range(0, size).forEach(col ->
                        System.out.println(grid[col][row].label + " ")));
    }
}
