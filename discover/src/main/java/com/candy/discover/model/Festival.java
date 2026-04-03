package com.candy.discover.model;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Data
@Entity
@Table(
        name = "festival",
        uniqueConstraints = @UniqueConstraint(columnNames = {"festival_name", "location", "year"})
)
public class Festival {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long festivalId;
    private String festivalName;
    private String location;
    private int year;

    @ManyToMany
    @JoinTable(
            name = "festival_lineup",
            joinColumns = @JoinColumn(name = "festival_id"),
            inverseJoinColumns = @JoinColumn(name = "artist_id"),
            uniqueConstraints = @UniqueConstraint(columnNames = {"festival_id", "artist_id"})
    )
    private List<Artist> lineup;
}
