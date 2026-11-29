package org.house;

import java.util.List;

public record HandValue(HandCategory category, List<Rank> tiebreakers)
        implements Comparable<HandValue>{
    @Override
    public int compareTo(HandValue other) {
        int categoryDiff = this.category().compareTo(other.category());
        if (categoryDiff != 0) {
            return categoryDiff;
        } else {
            for (int i = 0; i < this.tiebreakers().size(); i++) {
                int difference = this.tiebreakers().get(i)
                        .compareTo(other.tiebreakers().get(i));
                if (difference == 0) {
                    continue;
                } else {
                    return difference;
                }
            }
        }
        return 0;
    }
}
