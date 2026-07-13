package com.example.movie.dto;

import lombok.Getter;

@Getter
public class CreateMovieResponse {
    private final Long id;
    private final String title;

    public CreateMovieResponse(Long id, String title) {
        this.id = id;
        this.title = title;
    }
}
