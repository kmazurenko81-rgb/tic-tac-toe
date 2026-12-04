package com.example.tictactoe.interfaces;

import com.example.tictactoe.model.GameStatus;
import com.example.tictactoe.model.Mark;

public interface IGameRules {
    boolean isValidMove(IGameBoard board, int move);
    Mark checkWinner(IGameBoard board);
    boolean isDraw(IGameBoard board);
    GameStatus getGameStatus(IGameBoard board);
}