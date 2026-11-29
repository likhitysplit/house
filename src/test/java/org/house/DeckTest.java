package org.house;

import org.junit.Assert;
import org.junit.Test;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class DeckTest {

    // Helper: deal n cards from a deck into a list, in order.
    private List<Card> dealN(Deck deck, int n) {
        List<Card> dealt = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            dealt.add(deck.deal());
        }
        return dealt;
    }

    @Test
    public void newDeckHas52UniqueCards() {
        Deck deck = new Deck(5);
        Set<Card> seen = new HashSet<>(dealN(deck, 52));

        Assert.assertEquals(52, seen.size());
    }

    @Test
    public void sameSeedGivesSameDeal() {
        Deck deckA = new Deck(5);
        Deck deckB = new Deck(5);
        deckA.shuffle();
        deckB.shuffle();

        Assert.assertEquals(dealN(deckA, 5), dealN(deckB, 5));
    }

    @Test
    public void differentSeedsGiveDifferentDeals() {
        Deck deckA = new Deck(7);
        Deck deckB = new Deck(11);
        deckA.shuffle();
        deckB.shuffle();

        Assert.assertNotEquals(dealN(deckA, 5), dealN(deckB, 5));
    }

    @Test
    public void dealingPast52Throws() {
        Deck deck = new Deck(5);
        dealN(deck, 52);

        Assert.assertThrows(IllegalStateException.class, () -> deck.deal());
    }

    @Test
    public void shuffleAfterDealingRestoresFullDeck() {
        Deck deck = new Deck(5);
        deck.shuffle();
        dealN(deck, 5);      // first hand dealt

        deck.shuffle();      // new hand: should gather every card back
        Set<Card> seen = new HashSet<>(dealN(deck, 52));

        Assert.assertEquals(52, seen.size());
    }
}
