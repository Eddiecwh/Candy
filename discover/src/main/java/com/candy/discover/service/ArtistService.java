package com.candy.discover.service;

import com.candy.discover.model.Artist;
import com.candy.discover.repo.ArtistRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ArtistService {
    private final ArtistRepo artistRepo;

    public Artist createArtist(String name) {
        Artist artist = new Artist();
        artist.setArtistName(name);
        return artistRepo.save(artist);
    }

    public Optional<Artist> findArtistByName(String artistName) {
        return artistRepo.findByArtistName(artistName);
    }
}
