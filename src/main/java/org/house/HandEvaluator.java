package org.house;

import java.util.ArrayList;
import java.util.List;

public class HandEvaluator {

    public static HandCategory evaluate(List<Card> hand) {
        int quads = 0, trips = 0, pairs = 0;
        int[] rankCounts = countRanks(hand);
        for (int rankCount : rankCounts) {
            if (rankCount == 4) {
                quads++;
            } else if (rankCount == 3) {
                trips++;
            } else if (rankCount == 2) {
                pairs++;
            }
        }

        int straightTop = highestStraight(rankCounts);

        int flushSuit = -1;
        int[] suitCounts = countSuits(hand);
        for (int i = 0; i < suitCounts.length; i++) {
            if (suitCounts[i] >= 5) {
                flushSuit = i;
            }
        }

        int straightFlushTop = -1;
        if (flushSuit != -1) {
            List<Card> flushCards = new ArrayList<>();
            for (Card card : hand) {
                if (card.suit().ordinal() == flushSuit) {
                    flushCards.add(card);
                }
            }
            straightFlushTop = highestStraight(countRanks(flushCards));
        }

        // --- Decide, best hand first ---
        if (straightFlushTop != -1) {
            return HandCategory.STRAIGHT_FLUSH;
        } else if (quads >= 1) {
            return HandCategory.FOUR_OF_A_KIND;
        } else if ((trips >= 1 && pairs >= 1) || trips >= 2) {
            return HandCategory.FULL_HOUSE;
        } else if (flushSuit != -1) {
            return HandCategory.FLUSH;
        } else if (straightTop != -1) {
            return HandCategory.STRAIGHT;
        } else if (trips >= 1) {
            return HandCategory.THREE_OF_A_KIND;
        } else if (pairs >= 2) {
            return HandCategory.TWO_PAIR;
        } else if (pairs == 1) {
            return HandCategory.PAIR;
        }
        return HandCategory.HIGH_CARD;
    }

    private static int[] countRanks(List<Card> cards) {
        int[] rankCount = new int[Rank.values().length];
        for (Card card : cards) {
            rankCount[card.rank().ordinal()] += 1;
        }
        return rankCount;
    }

    private static int[] countSuits(List<Card> cards) {
        int[] suitCount = new int[Suit.values().length];
        for (Card card : cards) {
            suitCount[card.suit().ordinal()] += 1;
        }
        return suitCount;
    }


    private static int highestStraight(int[] rankCounts) {
        for (int top = 12; top >= 4; top--) {
            if (rankCounts[top] > 0
                    && rankCounts[top - 1] > 0
                    && rankCounts[top - 2] > 0
                    && rankCounts[top - 3] > 0
                    && rankCounts[top - 4] > 0) {
                return top;
            }
        }

        if (rankCounts[12] > 0
                && rankCounts[0] > 0
                && rankCounts[1] > 0
                && rankCounts[2] > 0
                && rankCounts[3] > 0) {
            return 3;
        }

        return -1;
    }
}