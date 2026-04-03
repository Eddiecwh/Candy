package com.candy.discover.model;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Data
@Entity
public class Artist {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long artistId;
    private String artistName;

    @ManyToMany(mappedBy = "lineup")
    private List<Festival> festivals;
}
