package com.example.movie.dto;

import lombok.Getter;

@Getter
public class updateMovieResponse {
    private final Long id;
    private final String title;

    public updateMovieResponse(Long id, String title) {
        this.id = id;
        this.title = title;
    }
}
