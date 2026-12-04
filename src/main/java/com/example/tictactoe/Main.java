package com.example.tictactoe;

import com.example.tictactoe.interfaces.IGameBoard;
import com.example.tictactoe.interfaces.IGameIO;
import com.example.tictactoe.interfaces.IGameRules;
import com.example.tictactoe.interfaces.IPlayer;
import com.example.tictactoe.model.Mark;
import com.example.tictactoe.service.AIPlayer;
import com.example.tictactoe.service.ConsoleGameIO;
import com.example.tictactoe.service.GameBoard;
import com.example.tictactoe.service.GameRules;
import com.example.tictactoe.service.HumanPlayer;

public class Main {
    public static void main(String[] args) {
        IGameBoard board = new GameBoard();
        IGameRules rules = new GameRules();
        IGameIO io = new ConsoleGameIO();
        IPlayer humanPlayer = new HumanPlayer(Mark.X, io);
        IPlayer aiPlayer = new AIPlayer(Mark.O);

        GameController controller = new GameController(board, rules, humanPlayer, aiPlayer, io);
        controller.start();
    }
}