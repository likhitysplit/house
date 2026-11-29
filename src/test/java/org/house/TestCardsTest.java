package org.house;

import org.junit.Assert;
import org.junit.Test;

import java.util.List;

public class TestCardsTest {

    @Test
    public void parsesRanks() {
        Assert.assertEquals(Rank.KING, TestCards.parseRank("K"));
        Assert.assertEquals(Rank.TEN, TestCards.parseRank("T"));
        Assert.assertEquals(Rank.TWO, TestCards.parseRank("2"));
    }

    @Test
    public void parsesSuits() {
        Assert.assertEquals(Suit.SPADES, TestCards.parseSuit("s"));
        Assert.assertEquals(Suit.HEARTS, TestCards.parseSuit("h"));
    }

    @Test
    public void parsesCard() {
        Assert.assertEquals(new Card(Rank.KING, Suit.SPADES), TestCards.parseCard("Ks"));
    }

    @Test
    public void parsesHandOfSeven() {
        List<Card> hand = TestCards.cards("Ks Kh Kd 7c 7s 2h 9d");

        Assert.assertEquals(7, hand.size());
        Assert.assertEquals(new Card(Rank.KING, Suit.SPADES), hand.get(0));
        Assert.assertEquals(new Card(Rank.NINE, Suit.DIAMONDS), hand.get(6));
    }

    @Test
    public void extraSpacesAreIgnored() {
        List<Card> hand = TestCards.cards("  Ks   Kh ");
        Assert.assertEquals(2, hand.size());
    }

    @Test
    public void unknownRankThrows() {
        Assert.assertThrows(IllegalArgumentException.class, () -> TestCards.parseRank("X"));
    }

    @Test
    public void badCardLengthThrows() {
        Assert.assertThrows(IllegalArgumentException.class, () -> TestCards.parseCard("K"));
        Assert.assertThrows(IllegalArgumentException.class, () -> TestCards.parseCard("10s"));
    }
}