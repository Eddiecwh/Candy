package com.candy.discover.dto.spotify;

import lombok.Data;

import java.util.List;

@Data
public class SpotifyTopTracksResponse {
    private List<SpotifyTrackDto> items;
}
