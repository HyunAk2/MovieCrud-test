package com.example.movie.dto;


import lombok.Getter;

@Getter
public class GetReviewResponse {
    private final Long id;
    private final String content;

    public GetReviewResponse(Long id, String content) {
        this.id = id;
        this.content = content;
    }
}