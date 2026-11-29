package org.house;

public enum Suit {
    HEART("♥"),
    SPADE("♠"),
    CLUB("♣"),
    DIAMOND("♦");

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
