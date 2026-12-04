package com.example.tictactoe.service;

import com.example.tictactoe.interfaces.IGameBoard;
import com.example.tictactoe.interfaces.IPlayer;
import com.example.tictactoe.model.Mark;
import java.util.List;
import java.util.Random;

public class AIPlayer implements IPlayer {
    private final Mark mark;
    private final Random random;

    public AIPlayer(Mark mark) {
        this.mark = mark;
        this.random = new Random();
    }

    @Override
    public Mark getMark() {
        return mark;
    }

    @Override
    public int makeMove(IGameBoard board) {
        List<Integer> availableMoves = board.getAvailableMoves();
        int randomIndex = random.nextInt(availableMoves.size());
        return availableMoves.get(randomIndex);
    }
}