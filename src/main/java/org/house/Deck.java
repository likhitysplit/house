package org.house;


import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;

public class Deck {

    // PRIVATE INSTANCE VARIABLES
    private final ArrayList<Card> cards;
    private final Random random;
    private int next = 0;

    // CONSTRUCTOR
    public Deck() {
        this.cards = this.createFreshDeck();
        this.random = new Random();
    }

    // CONSTRUCTOR FOR REPRODUCIBLE SHUFFLES
    public Deck(long seed) {
        this.cards = this.createFreshDeck();
        this.random = new Random(seed);
    }

    /*
    creates a fresh deck. iterates through Suit and
    Rank enums to create every card and add them to
    the newDeck ArrayList. returns newDeck.
     */
    private ArrayList<Card> createFreshDeck() {
        ArrayList<Card> newDeck = new ArrayList<>();
        for (Suit suit : Suit.values()) {
            for (Rank rank : Rank.values()) {
                newDeck.add(new Card(rank, suit));
            }
        }
        return newDeck;
    }

    public void shuffle() {
        Collections.shuffle(cards, random);
        next = 0;
    }

    public Card deal() {
        if (next >= cards.size()) {
            throw new IllegalStateException("no cards left: all 52 have been dealt");
        }
        Card currCard = cards.get(next);
        next++;
        return currCard;
    }

    public int remaining() {
        return cards.size() - next;
    }
}
