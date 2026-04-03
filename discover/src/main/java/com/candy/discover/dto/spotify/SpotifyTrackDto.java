package com.candy.discover.dto.spotify;

import lombok.Data;
import java.util.List;

@Data
public class SpotifyTrackDto {
    private String name;
    private List<SpotifyArtistDto> artists;
}
