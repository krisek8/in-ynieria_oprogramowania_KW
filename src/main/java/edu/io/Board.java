package edu.io;

public class Board {
    public int size = 10;
    private Token[][] grid;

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
        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                grid[col][row] = new Token("・");
            }
        }
    }

    public void display() {
        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                System.out.print(grid[col][row].label + " ");
            }
            System.out.println();
        }
    }
}
