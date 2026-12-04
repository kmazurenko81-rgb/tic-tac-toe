package com.example.tictactoe;

import com.example.tictactoe.interfaces.IGameBoard;
import com.example.tictactoe.interfaces.IGameIO;
import com.example.tictactoe.interfaces.IGameRules;
import com.example.tictactoe.interfaces.IPlayer;
import com.example.tictactoe.model.GameStatus;

public class GameController {
    private final IGameBoard board;
    private final IGameRules rules;
    private final IPlayer humanPlayer;
    private final IPlayer aiPlayer;
    private final IGameIO io;

    public GameController(IGameBoard board, IGameRules rules, IPlayer humanPlayer, IPlayer aiPlayer, IGameIO io) {
        this.board = board;
        this.rules = rules;
        this.humanPlayer = humanPlayer;
        this.aiPlayer = aiPlayer;
        this.io = io;
    }

    public void start() {
        board.reset();
        io.displayMessage("=== Гра Хрестики-Нулики почалася! ===");
        IPlayer currentPlayer = humanPlayer;

        while (rules.getGameStatus(board) == GameStatus.IN_PROGRESS) {
            io.displayBoard(board);

            int move = currentPlayer.makeMove(board);

            if (!rules.isValidMove(board, move)) {
                io.displayMessage("Неправильний хід! Клітинка зайнята або не існує. Спробуйте ще раз.");
                continue;
            }

            int row = (move - 1) / 3;
            int col = (move - 1) % 3;
            board.setCell(row, col, currentPlayer.getMark());

            if (currentPlayer == aiPlayer) {
                io.displayMessage("Комп'ютер обрав клітинку: " + move);
            }

            // Передача хода
            currentPlayer = (currentPlayer == humanPlayer) ? aiPlayer : humanPlayer;
        }

        io.displayBoard(board);
        io.displayResult(rules.getGameStatus(board));
    }
}