package com.candy.discover.dto.spotify;

import lombok.Data;

import java.util.List;

@Data
public class SpotifyArtistDto {
    private String name;
    private List<String> genres;
}
