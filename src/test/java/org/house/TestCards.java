package org.house;

import java.util.ArrayList;
import java.util.List;

public class TestCards {

    static Rank parseRank(String symbol) {
        for (Rank rank : Rank.values()) {
            if (rank.getSymbol().equals(symbol)) {
                return rank;
            }
        }
        throw new IllegalArgumentException("unknown rank: " + symbol);
    }

    static Suit parseSuit(String symbol) {
        // TODO: same idea as parseRank, but with Suit
        for (Suit suit : Suit.values()) {
            if (suit.getSymbol().equals(symbol)) {
                return suit;
            }
        }
        throw new IllegalArgumentException("unknown suit: " + symbol);
    }

    static Card parseCard(String text) {
        if (text.length() != 2) {
            throw new IllegalArgumentException("bad card: " + text);
        }
        String rankSymbol = text.substring(0,1);
        Rank cardRank = parseRank(rankSymbol);

        String suitSymbol = text.substring(1);
        Suit cardSuit = parseSuit(suitSymbol);

        return new Card(cardRank, cardSuit);
    }

    static List<Card> cards(String hand) {
        String[] cardStrings = hand.trim().split("\\s+");
        List<Card> cardsInHand = new ArrayList<>();
        for (String cardString : cardStrings) {
            cardsInHand.add(parseCard(cardString));
        }
        return cardsInHand;
    }
}