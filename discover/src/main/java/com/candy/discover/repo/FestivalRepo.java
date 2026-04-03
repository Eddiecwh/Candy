package com.candy.discover.repo;

import com.candy.discover.model.Festival;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;


@Repository
public interface FestivalRepo extends JpaRepository<Festival, Long> {
    public Festival findByFestivalName(String festivalName);

    public Optional<Festival> findByFestivalNameAndLocationAndYear(String festivalName, String location, int year);
}
