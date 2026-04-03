package com.candy.discover.dto;

public enum MatchTier {
    PERFECT_MATCH,
    STRONG_MATCH,
    WORTH_CHECKING_OUT,
    DEJA_VU,
    WILD_CARD;

    public static MatchTier findMatchTier(Integer artistPosition, int trackCount) {
        if (artistPosition == null) {
            return trackCount > 0 ? DEJA_VU : WILD_CARD;
        }

        if (artistPosition <= 10) return PERFECT_MATCH;
        if (artistPosition <= 30) return STRONG_MATCH;
        return WORTH_CHECKING_OUT;
    }
}

