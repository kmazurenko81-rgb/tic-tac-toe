package com.example.tictactoe.service;

import com.example.tictactoe.interfaces.IGameBoard;
import com.example.tictactoe.interfaces.IGameRules;
import com.example.tictactoe.model.GameStatus;
import com.example.tictactoe.model.Mark;

public class GameRules implements IGameRules {

    @Override
    public boolean isValidMove(IGameBoard board, int move) {
        if (move < 1 || move > 9) {
            return false;
        }
        int row = (move - 1) / 3;
        int col = (move - 1) % 3;
        return board.isCellEmpty(row, col);
    }

    @Override
    public Mark checkWinner(IGameBoard board) {
        // Проверка строк и столбцов
        for (int i = 0; i < 3; i++) {
            if (board.getCell(i, 0) != Mark.EMPTY &&
                    board.getCell(i, 0) == board.getCell(i, 1) &&
                    board.getCell(i, 1) == board.getCell(i, 2)) {
                return board.getCell(i, 0);
            }
            if (board.getCell(0, i) != Mark.EMPTY &&
                    board.getCell(0, i) == board.getCell(1, i) &&
                    board.getCell(1, i) == board.getCell(2, i)) {
                return board.getCell(0, i);
            }
        }

        // Проверка диагоналей
        if (board.getCell(0, 0) != Mark.EMPTY &&
                board.getCell(0, 0) == board.getCell(1, 1) &&
                board.getCell(1, 1) == board.getCell(2, 2)) {
            return board.getCell(0, 0);
        }
        if (board.getCell(0, 2) != Mark.EMPTY &&
                board.getCell(0, 2) == board.getCell(1, 1) &&
                board.getCell(1, 1) == board.getCell(2, 0)) {
            return board.getCell(0, 2);
        }

        return Mark.EMPTY;
    }

    @Override
    public boolean isDraw(IGameBoard board) {
        return checkWinner(board) == Mark.EMPTY && board.isFull();
    }

    @Override
    public GameStatus getGameStatus(IGameBoard board) {
        Mark winner = checkWinner(board);
        if (winner == Mark.X) {
            return GameStatus.X_WON;
        }
        if (winner == Mark.O) {
            return GameStatus.O_WON;
        }
        if (isDraw(board)) {
            return GameStatus.DRAW;
        }
        return GameStatus.IN_PROGRESS;
    }
}