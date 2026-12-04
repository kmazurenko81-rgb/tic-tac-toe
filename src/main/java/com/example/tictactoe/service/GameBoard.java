package com.example.tictactoe.service;

import com.example.tictactoe.interfaces.IGameBoard;
import com.example.tictactoe.model.Mark;
import java.util.ArrayList;
import java.util.List;

public class GameBoard implements IGameBoard {
    private static final int SIZE = 3;
    private final Mark[][] grid;

    public GameBoard() {
        this.grid = new Mark[SIZE][SIZE];
        reset();
    }

    @Override
    public Mark getCell(int row, int col) {
        return grid[row][col];
    }

    @Override
    public void setCell(int row, int col, Mark mark) {
        grid[row][col] = mark;
    }

    @Override
    public boolean isCellEmpty(int row, int col) {
        return grid[row][col] == Mark.EMPTY;
    }

    @Override
    public List<Integer> getAvailableMoves() {
        List<Integer> available = new ArrayList<>();
        for (int row = 0; row < SIZE; row++) {
            for (int col = 0; col < SIZE; col++) {
                if (isCellEmpty(row, col)) {
                    // Переводим координаты (row, col) в номер клетки 1..9
                    available.add(row * SIZE + col + 1);
                }
            }
        }
        return available;
    }

    @Override
    public boolean isFull() {
        return getAvailableMoves().isEmpty();
    }

    @Override
    public void reset() {
        for (int row = 0; row < SIZE; row++) {
            for (int col = 0; col < SIZE; col++) {
                grid[row][col] = Mark.EMPTY;
            }
        }
    }
}