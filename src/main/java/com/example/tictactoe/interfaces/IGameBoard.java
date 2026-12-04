package com.example.tictactoe.interfaces;

import com.example.tictactoe.model.Mark;
import java.util.List;

public interface IGameBoard {
    Mark getCell(int row, int col);
    void setCell(int row, int col, Mark mark);
    boolean isCellEmpty(int row, int col);
    List<Integer> getAvailableMoves(); // Возвращает номера свободных клеток (1-9)
    boolean isFull();
    void reset();
}