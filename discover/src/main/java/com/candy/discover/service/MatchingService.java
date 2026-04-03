package com.candy.discover.service;

import com.candy.discover.dto.ArtistMatchResultDto;
import com.candy.discover.dto.MatchTier;
import com.candy.discover.dto.spotify.SpotifyArtistDto;
import com.candy.discover.dto.spotify.SpotifyTrackDto;
import com.candy.discover.model.Artist;
import lombok.RequiredArgsConstructor;
import org.springframework.security.oauth2.core.OAuth2AccessToken;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
@RequiredArgsConstructor
public class MatchingService {
    private final SpotifyService spotifyService;
    private final FestivalService festivalService;

    public List<ArtistMatchResultDto> match(long festivalId, OAuth2AccessToken accessToken) {
        Map<String, Integer> topArtistMap = new HashMap<>();
        List<ArtistMatchResultDto> matchResult = new ArrayList<>();
        Map<String, List<String>> tracksByArtists = new HashMap<>();

        // call spotifyService to getTopArtists
        List<SpotifyArtistDto> topArtists = spotifyService.getTopArtists(accessToken);
        // call spotifyService to getTopTracks
        List<SpotifyTrackDto> topTracks = new ArrayList<>();
        topTracks.addAll(spotifyService.getTopTracks(accessToken, 0));
        topTracks.addAll(spotifyService.getTopTracks(accessToken, 50));

        for (SpotifyTrackDto track : topTracks) {
            for (SpotifyArtistDto artist : track.getArtists()) {
                List<String> artistTracks = tracksByArtists.getOrDefault(artist.getName(), new ArrayList<>());
                artistTracks.add(track.getName());
                tracksByArtists.put(artist.getName(), artistTracks);
            }
        }

        // call festivalService to get lineup
        List<Artist> lineup = festivalService.getLineup(festivalId);

        // Build hashmap of topArtists and their positions
        for (int i = 0; i < topArtists.size(); i++) {
            topArtistMap.put(topArtists.get(i).getName(), i + 1);
        }

        for (Artist artist : lineup) {
            Integer position = topArtistMap.get(artist.getArtistName());
            List<String> knownTracks = tracksByArtists.getOrDefault(artist.getArtistName(), new ArrayList<>());

            ArtistMatchResultDto artistMatch = new ArtistMatchResultDto(
                    artist.getArtistName(),
                    MatchTier.findMatchTier(position, knownTracks.size()),
                    position,
                    knownTracks);
            matchResult.add(artistMatch);
        }

        matchResult.sort(
                Comparator.comparing(ArtistMatchResultDto::matchTier)
                .thenComparing(ArtistMatchResultDto::position,
                        Comparator.nullsLast(Comparator.naturalOrder())));

        return matchResult;
    }
}
