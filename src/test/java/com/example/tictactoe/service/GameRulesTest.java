package com.example.tictactoe.service;

import com.example.tictactoe.interfaces.IGameBoard;
import com.example.tictactoe.interfaces.IGameRules;
import com.example.tictactoe.interfaces.IPlayer;
import com.example.tictactoe.model.GameStatus;
import com.example.tictactoe.model.Mark;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GameRulesTest {

    private IGameBoard board;
    private IGameRules rules;

    @BeforeEach
    void setUp() {
        board = new GameBoard();
        rules = new GameRules();
    }

    @Test
    void testValidAndInvalidMoves() {
        assertTrue(rules.isValidMove(board, 1));
        assertFalse(rules.isValidMove(board, 0));
        assertFalse(rules.isValidMove(board, 10));

        // Занимаем клетку 1 (координаты 0, 0)
        board.setCell(0, 0, Mark.X);
        assertFalse(rules.isValidMove(board, 1));
    }

    @Test
    void testHorizontalWin() {
        board.setCell(0, 0, Mark.X);
        board.setCell(0, 1, Mark.X);
        board.setCell(0, 2, Mark.X);

        assertEquals(Mark.X, rules.checkWinner(board));
        assertEquals(GameStatus.X_WON, rules.getGameStatus(board));
    }

    @Test
    void testVerticalWin() {
        board.setCell(0, 1, Mark.O);
        board.setCell(1, 1, Mark.O);
        board.setCell(2, 1, Mark.O);

        assertEquals(Mark.O, rules.checkWinner(board));
        assertEquals(GameStatus.O_WON, rules.getGameStatus(board));
    }

    @Test
    void testDiagonalWin() {
        board.setCell(0, 0, Mark.X);
        board.setCell(1, 1, Mark.X);
        board.setCell(2, 2, Mark.X);

        assertEquals(Mark.X, rules.checkWinner(board));
        assertEquals(GameStatus.X_WON, rules.getGameStatus(board));
    }

    @Test
    void testDrawCondition() {
        // Заполняем поле без победителя:
        // X | O | X
        // X | X | O
        // O | X | O
        board.setCell(0, 0, Mark.X);
        board.setCell(0, 1, Mark.O);
        board.setCell(0, 2, Mark.X);
        board.setCell(1, 0, Mark.X);
        board.setCell(1, 1, Mark.X);
        board.setCell(1, 2, Mark.O);
        board.setCell(2, 0, Mark.O);
        board.setCell(2, 1, Mark.X);
        board.setCell(2, 2, Mark.O);

        assertTrue(rules.isDraw(board));
        assertEquals(GameStatus.DRAW, rules.getGameStatus(board));
    }

    @Test
    void testAIPlayerChoosesOnlyAvailableCell() {
        // Заполняем все клетки, кроме клетки 9 (координаты 2, 2)
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                if (row == 2 && col == 2) continue;
                board.setCell(row, col, Mark.X);
            }
        }

        IPlayer ai = new AIPlayer(Mark.O);
        int chosenMove = ai.makeMove(board);

        assertEquals(9, chosenMove);
        assertTrue(rules.isValidMove(board, chosenMove));
    }
}