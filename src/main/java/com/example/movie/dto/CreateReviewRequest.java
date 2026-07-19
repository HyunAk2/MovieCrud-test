package com.example.movie.dto;

import lombok.Getter;

@Getter
public class CreateReviewRequest {
    private String content;
    private Long movieId;
}
