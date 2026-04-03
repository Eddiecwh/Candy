package com.candy.discover.repo;

import com.candy.discover.model.Artist;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ArtistRepo extends JpaRepository<Artist, Long> {
    public Optional<Artist> findByArtistName(String artistName);
}
