package org.house;

import org.junit.Assert;
import org.junit.Test;

import java.util.List;

public class TestHandValues {

    @Test
    public void flushBeatsStraight() {
        HandValue flush = new HandValue(HandCategory.FLUSH,
                List.of(Rank.NINE, Rank.SEVEN, Rank.SIX, Rank.FOUR, Rank.TWO));
        HandValue straight = new HandValue(HandCategory.STRAIGHT,
                List.of(Rank.ACE));

        Assert.assertTrue(flush.compareTo(straight) > 0);
    }

    @Test
    public void betterKickerWins() {
        HandValue aceKicker = new HandValue(HandCategory.PAIR,
                List.of(Rank.KING, Rank.ACE, Rank.NINE, Rank.SEVEN));
        HandValue queenKicker = new HandValue(HandCategory.PAIR,
                List.of(Rank.KING, Rank.QUEEN, Rank.NINE, Rank.SEVEN));

        Assert.assertTrue(aceKicker.compareTo(queenKicker) > 0);
    }

    @Test
    public void swappingHandsFlipsTheResult() {
        HandValue aceKicker = new HandValue(HandCategory.PAIR,
                List.of(Rank.KING, Rank.ACE, Rank.NINE, Rank.SEVEN));
        HandValue queenKicker = new HandValue(HandCategory.PAIR,
                List.of(Rank.KING, Rank.QUEEN, Rank.NINE, Rank.SEVEN));

        Assert.assertTrue(queenKicker.compareTo(aceKicker) < 0);
    }

    @Test
    public void identicalHandsTie() {
        HandValue a = new HandValue(HandCategory.PAIR,
                List.of(Rank.KING, Rank.ACE, Rank.NINE, Rank.SEVEN));
        HandValue b = new HandValue(HandCategory.PAIR,
                List.of(Rank.KING, Rank.ACE, Rank.NINE, Rank.SEVEN));

        Assert.assertEquals(0, a.compareTo(b));
    }

    @Test
    public void lastKickerStillCounts() {
        HandValue sevenKicker = new HandValue(HandCategory.PAIR,
                List.of(Rank.KING, Rank.ACE, Rank.NINE, Rank.SEVEN));
        HandValue sixKicker = new HandValue(HandCategory.PAIR,
                List.of(Rank.KING, Rank.ACE, Rank.NINE, Rank.SIX));

        Assert.assertTrue(sevenKicker.compareTo(sixKicker) > 0);
    }

    @Test
    public void higherPairBeatsBetterKickers() {
        HandValue acesWithJunk = new HandValue(HandCategory.PAIR,
                List.of(Rank.ACE, Rank.TWO, Rank.THREE, Rank.FOUR));
        HandValue kingsWithGoodKickers = new HandValue(HandCategory.PAIR,
                List.of(Rank.KING, Rank.ACE, Rank.QUEEN, Rank.JACK));

        Assert.assertTrue(acesWithJunk.compareTo(kingsWithGoodKickers) > 0);
    }
}