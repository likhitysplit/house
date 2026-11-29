package org.house;

public enum Suit {
    HEARTS("h"),
    SPADES("s"),
    CLUBS("c"),
    DIAMONDS("d");

    private String symbol;

    Suit (String symbol) {
        this.symbol = symbol;
    }

    public String getSymbol() {
        return this.symbol;
    }

    @Override
    public String toString() {
        return this.symbol;
    }
}
