package com.candy.discover.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
public class FestivalRequestDto {
    private String festivalName;
    private String location;
    private int year;
    private List<String> artists;
}
