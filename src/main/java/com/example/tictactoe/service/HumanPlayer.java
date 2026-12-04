package com.example.tictactoe.service;

import com.example.tictactoe.interfaces.IGameBoard;
import com.example.tictactoe.interfaces.IGameIO;
import com.example.tictactoe.interfaces.IPlayer;
import com.example.tictactoe.model.Mark;

public class HumanPlayer implements IPlayer {
    private final Mark mark;
    private final IGameIO io;

    public HumanPlayer(Mark mark, IGameIO io) {
        this.mark = mark;
        this.io = io;
    }

    @Override
    public Mark getMark() {
        return mark;
    }

    @Override
    public int makeMove(IGameBoard board) {
        io.displayMessage("Ваш хід (" + mark + "). Оберіть вільну клітинку (1-9):");
        return io.readMove();
    }
}