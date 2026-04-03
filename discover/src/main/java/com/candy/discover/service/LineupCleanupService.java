package com.candy.discover.service;

import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class LineupCleanupService {

    public List<String> cleanArtistName(String rawName) {
        String result = rawName
                .replaceAll("\\(.*?\\)", "")
                .trim();
        String[] artists = result.split(" B2B ");

        return Arrays.stream(artists).map(String::trim).collect(Collectors.toList());
    }
}
