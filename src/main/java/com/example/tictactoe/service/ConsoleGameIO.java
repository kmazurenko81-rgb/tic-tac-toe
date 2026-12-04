package com.example.tictactoe.service;

import com.example.tictactoe.interfaces.IGameBoard;
import com.example.tictactoe.interfaces.IGameIO;
import com.example.tictactoe.model.GameStatus;
import com.example.tictactoe.model.Mark;
import java.util.Scanner;

public class ConsoleGameIO implements IGameIO {
    private final Scanner scanner;

    public ConsoleGameIO() {
        this.scanner = new Scanner(System.in);
    }

    @Override
    public void displayBoard(IGameBoard board) {
        System.out.println();
        for (int row = 0; row < 3; row++) {
            StringBuilder line = new StringBuilder();
            for (int col = 0; col < 3; col++) {
                Mark cell = board.getCell(row, col);
                // Если клетка пустая — выводим её номер (1..9), иначе X или O
                String display = (cell == Mark.EMPTY)
                        ? String.valueOf(row * 3 + col + 1)
                        : cell.toString();
                line.append(display);
                if (col < 2) {
                    line.append("|");
                }
            }
            System.out.println(line);
        }
        System.out.println();
    }

    @Override
    public int readMove() {
        while (!scanner.hasNextInt()) {
            displayMessage("Некоректне введення! Введіть число від 1 до 9:");
            scanner.next();
        }
        return scanner.nextInt();
    }

    @Override
    public void displayMessage(String message) {
        System.out.println(message);
    }

    @Override
    public void displayResult(GameStatus status) {
        switch (status) {
            case X_WON -> System.out.println("Вітаємо! Ви перемогли (X)!");
            case O_WON -> System.out.println("Переміг комп'ютер (O)!");
            case DRAW -> System.out.println("Гра завершилася нічиєю!");
            default -> System.out.println("Гра триває.");
        }
    }
}