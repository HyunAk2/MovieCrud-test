package com.example.movie.dto;

import lombok.Getter;

@Getter
public class CreateReviewResponse {
    private final Long id;
    private final String content;
    private final Long MovieId;

    public CreateReviewResponse(Long id, String content, Long movieId) {
        this.id = id;
        this.content = content;


        MovieId = movieId;
    }
}