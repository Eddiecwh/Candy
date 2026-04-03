package com.candy.discover.dto;

import java.util.List;

public record ArtistMatchResultDto (
        String artistName,
        MatchTier matchTier,
        Integer position,
        List<String> tracks
) {}

