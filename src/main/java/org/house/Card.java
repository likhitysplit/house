package org.house;

public record Card(Rank rank, Suit suit) {
    @Override
    public String toString() {
        return this.rank().toString() + " " + this.suit().toString();
    }
}
