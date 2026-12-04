package com.example.tictactoe.interfaces;

import com.example.tictactoe.model.Mark;

public interface IPlayer {
    Mark getMark();
    int makeMove(IGameBoard board);
}