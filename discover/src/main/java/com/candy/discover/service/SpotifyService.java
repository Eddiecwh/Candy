package com.candy.discover.service;

import com.candy.discover.dto.spotify.SpotifyArtistDto;
import com.candy.discover.dto.spotify.SpotifyTopArtistsResponse;
import com.candy.discover.dto.spotify.SpotifyTopTracksResponse;
import com.candy.discover.dto.spotify.SpotifyTrackDto;
import lombok.RequiredArgsConstructor;
import org.springframework.security.oauth2.core.OAuth2AccessToken;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SpotifyService {
    private final RestClient restClient;

    public List<SpotifyArtistDto> getTopArtists(OAuth2AccessToken accessToken) {
        // use rest client to make request to endpoint /me/top/artists
        SpotifyTopArtistsResponse response = restClient
                .get().uri("https://api.spotify.com/v1/me/top/artists?limit=50")
                .header("Authorization", "Bearer " + accessToken.getTokenValue())
                .retrieve().body(SpotifyTopArtistsResponse.class);

        return response == null ? List.of() : response.getItems();
    }

    public List<SpotifyTrackDto> getTopTracks(OAuth2AccessToken accessToken, int offSet) {
        SpotifyTopTracksResponse response = restClient.get().uri(uri -> uri
                        .scheme("https")
                        .host("api.spotify.com")
                        .path("/v1/me/top/tracks")
                        .queryParam("limit", 50)
                        .queryParam("offset", offSet)
                        .build())
                .header("Authorization", "Bearer " + accessToken.getTokenValue())
                .retrieve().body(SpotifyTopTracksResponse.class);

        return response == null ? List.of() : response.getItems();
    }
}
