package com.candy.discover.service;

import com.candy.discover.dto.FestivalRequestDto;
import com.candy.discover.model.Artist;
import com.candy.discover.model.Festival;
import com.candy.discover.repo.FestivalRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class FestivalService {
    private final FestivalRepo festivalRepo;
    private final LineupCleanupService lineupCleanupService;
    private final ArtistService artistService;

    public List<Artist> getLineup(long festivalId) {
        return festivalRepo.findById(festivalId)
                .map(Festival::getLineup)
                .orElse(new ArrayList<>());
    }

    public String addFestival(FestivalRequestDto festivalRequestDto) {
        if (festivalRepo.findByFestivalNameAndLocationAndYear(
                festivalRequestDto.getFestivalName(),
                festivalRequestDto.getLocation(),
                festivalRequestDto.getYear()).isPresent()) {
            return "Festival already exists";
        } else {
            // create and save new festival entity from DTO
            // for each rar artist
            // clean it with our lineupCleanupService
            //
        }
    }

}
