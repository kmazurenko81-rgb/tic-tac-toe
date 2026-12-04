package com.example.tictactoe.model;

public enum Mark {
    EMPTY(" "),
    X("X"),
    O("O");

    private final String symbol;

    Mark(String symbol) {
        this.symbol = symbol;
    }

    @Override
    public String toString() {
        return symbol;
    }
}