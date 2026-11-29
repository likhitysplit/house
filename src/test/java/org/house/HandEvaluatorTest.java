package org.house;

import org.junit.Assert;
import org.junit.Test;

import java.util.List;

public class HandEvaluatorTest {

    @Test
    public void highCard() {
        List<Card> hand = TestCards.cards("2c 5d 9h Js Kc 3d 7s");
        Assert.assertEquals(HandCategory.HIGH_CARD, HandEvaluator.evaluate(hand));
    }

    @Test
    public void pair() {
        List<Card> hand = TestCards.cards("Ks Kh 2c 5d 9h Js 3d");
        Assert.assertEquals(HandCategory.PAIR, HandEvaluator.evaluate(hand));
    }

    @Test
    public void twoPair() {
        List<Card> hand = TestCards.cards("Ks Kh 9c 9d 2h Js 3d");
        Assert.assertEquals(HandCategory.TWO_PAIR, HandEvaluator.evaluate(hand));
    }

    @Test
    public void threePairsIsTwoPair() {
        List<Card> hand = TestCards.cards("Ks Kh 9c 9d 2h 2s 3d");
        Assert.assertEquals(HandCategory.TWO_PAIR, HandEvaluator.evaluate(hand));
    }

    @Test
    public void threeOfAKind() {
        List<Card> hand = TestCards.cards("Ks Kh Kd 9c 2h Js 3d");
        Assert.assertEquals(HandCategory.THREE_OF_A_KIND, HandEvaluator.evaluate(hand));
    }

    @Test
    public void straight() {
        List<Card> hand = TestCards.cards("5c 6d 7h 8s 9c Qd Qs");
        Assert.assertEquals(HandCategory.STRAIGHT, HandEvaluator.evaluate(hand));
    }

    @Test
    public void wheelIsStraight() {
        List<Card> hand = TestCards.cards("Ah 2c 3d 4s 5h Kd 9c");
        Assert.assertEquals(HandCategory.STRAIGHT, HandEvaluator.evaluate(hand));
    }

    @Test
    public void aceHighStraight() {
        List<Card> hand = TestCards.cards("Th Jc Qd Ks Ah 2d 3c");
        Assert.assertEquals(HandCategory.STRAIGHT, HandEvaluator.evaluate(hand));
    }

    @Test
    public void noWrapAroundStraight() {
        List<Card> hand = TestCards.cards("Qh Kc Ad 2s 3h 8d 9c");
        Assert.assertEquals(HandCategory.HIGH_CARD, HandEvaluator.evaluate(hand));
    }

    @Test
    public void flush() {
        List<Card> hand = TestCards.cards("2h 6h 9h Jh Kh 3c 4d");
        Assert.assertEquals(HandCategory.FLUSH, HandEvaluator.evaluate(hand));
    }

    @Test
    public void fullHouse() {
        List<Card> hand = TestCards.cards("Ks Kh Kd 7c 7s 2h 9d");
        Assert.assertEquals(HandCategory.FULL_HOUSE, HandEvaluator.evaluate(hand));
    }

    @Test
    public void twoTripsIsFullHouse() {
        List<Card> hand = TestCards.cards("Ks Kh Kd 7c 7s 7h 9d");
        Assert.assertEquals(HandCategory.FULL_HOUSE, HandEvaluator.evaluate(hand));
    }

    @Test
    public void quadsBeatFullHouse() {
        List<Card> hand = TestCards.cards("Ks Kh Kd Kc 7s 7h 9d");
        Assert.assertEquals(HandCategory.FOUR_OF_A_KIND, HandEvaluator.evaluate(hand));
    }

    @Test
    public void straightFlush() {
        List<Card> hand = TestCards.cards("5h 6h 7h 8h 9h Kc 2d");
        Assert.assertEquals(HandCategory.STRAIGHT_FLUSH, HandEvaluator.evaluate(hand));
    }

    @Test
    public void wheelStraightFlush() {
        List<Card> hand = TestCards.cards("Ah 2h 3h 4h 5h Kc 9d");
        Assert.assertEquals(HandCategory.STRAIGHT_FLUSH, HandEvaluator.evaluate(hand));
    }

    @Test
    public void straightAndFlushButNotStraightFlush() {
        List<Card> hand = TestCards.cards("5h 6h 7h 8h 9c Kh 2d");
        Assert.assertEquals(HandCategory.FLUSH, HandEvaluator.evaluate(hand));
    }
}
