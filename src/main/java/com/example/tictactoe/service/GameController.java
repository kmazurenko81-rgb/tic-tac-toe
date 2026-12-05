package com.example.tictactoe.service;

import com.example.tictactoe.interfaces.IGameBoard;
import com.example.tictactoe.interfaces.IGameIO;
import com.example.tictactoe.interfaces.IGameRules;
import com.example.tictactoe.interfaces.IPlayer;
import com.example.tictactoe.model.GameStatus;
import com.example.tictactoe.model.Mark;

public class GameController {
    private static final int WINS_TO_FINISH = 3;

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
        int humanWins = 0;
        int aiWins = 0;
        int round = 1;

        io.displayMessage("=== Гра до " + WINS_TO_FINISH + " перемог почалась! ===");

        while (humanWins < WINS_TO_FINISH && aiWins < WINS_TO_FINISH) {
            board.reset();
            io.displayMessage("\n--- Раунд " + round + " ---");

            GameStatus roundResult = playSingleRound();

            if (isHumanWinner(roundResult)) {
                humanWins++;
            } else if (isAiWinner(roundResult)) {
                aiWins++;
            }

            io.displayMessage("Поточний рахунок - Гравець: " + humanWins + " | Комп'ютер: " + aiWins);
            round++;
        }

        io.displayMessage("\n========================================");
        if (humanWins == WINS_TO_FINISH) {
            io.displayMessage("Вітаємо! Ви виграли серію з рахунком " + humanWins + ":" + aiWins + "!");
        } else {
            io.displayMessage("Комп'ютер виграв серію з рахунком " + aiWins + ":" + humanWins + "!");
        }
        io.displayMessage("========================================");
    }

    private GameStatus playSingleRound() {
        IPlayer currentPlayer = (humanPlayer.getMark() == Mark.X) ? humanPlayer : aiPlayer;
        GameStatus status = GameStatus.IN_PROGRESS;

        while (status == GameStatus.IN_PROGRESS) {
            io.displayBoard(board);

            int move = currentPlayer.makeMove(board);
            while (!rules.isValidMove(board, move)) {
                io.displayMessage("Некоректний перебіг! Виберіть вільну клітинку від 1 до 9.");
                move = currentPlayer.makeMove(board);
            }

            int row = (move - 1) / 3;
            int col = (move - 1) % 3;
            board.setCell(row, col, currentPlayer.getMark());

            status = rules.getGameStatus(board);
            currentPlayer = (currentPlayer == humanPlayer) ? aiPlayer : humanPlayer;
        }

        io.displayBoard(board);
        io.displayResult(status);
        return status;
    }

    private boolean isHumanWinner(GameStatus status) {
        return (status == GameStatus.X_WON && humanPlayer.getMark() == Mark.X)
                || (status == GameStatus.O_WON && humanPlayer.getMark() == Mark.O);
    }

    private boolean isAiWinner(GameStatus status) {
        return (status == GameStatus.X_WON && aiPlayer.getMark() == Mark.X)
                || (status == GameStatus.O_WON && aiPlayer.getMark() == Mark.O);
    }
}