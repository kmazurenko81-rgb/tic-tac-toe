package com.example.tictactoe.interfaces;

import com.example.tictactoe.model.GameStatus;

public interface IGameIO {
    void displayBoard(IGameBoard board);
    int readMove();
    void displayMessage(String message);
    void displayResult(GameStatus status);
}