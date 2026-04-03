package com.candy.discover.controller;

import com.candy.discover.service.MatchingService;
import com.candy.discover.service.SpotifyService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.oauth2.client.OAuth2AuthorizedClient;
import org.springframework.security.oauth2.client.annotation.RegisteredOAuth2AuthorizedClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/discover")
@RequiredArgsConstructor
public class DiscoverController {
    private final MatchingService matchingService;
    private final SpotifyService spotifyService;

    @GetMapping("/match/{festivalId}")
    public ResponseEntity<?> getMatch(
            @PathVariable long festivalId,
            @RegisteredOAuth2AuthorizedClient("spotify") OAuth2AuthorizedClient authorizedClient) {
        return new ResponseEntity<>(matchingService.match(festivalId, authorizedClient.getAccessToken()), HttpStatus.OK);
    }

    @GetMapping("/spotify/getTopArtists")
    public ResponseEntity<?> getTopArtists(
            @RegisteredOAuth2AuthorizedClient("spotify") OAuth2AuthorizedClient authorizedClient) {
        return new ResponseEntity<>(spotifyService.getTopArtists(authorizedClient.getAccessToken()), HttpStatus.OK);
    }
}
