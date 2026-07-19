package com.example.movie.controller;

// 변경: CreateMovieRequest를 지우고 CreateReviewRequest를 임포트합니다.
import com.example.movie.dto.CreateReviewRequest;
import com.example.movie.dto.CreateReviewResponse;
import com.example.movie.dto.GetReviewResponse;
import com.example.movie.service.ReviewService;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class ReviewController {

    private final ReviewService reviewService;

    // 1. 리뷰 등록
    @PostMapping("/reviews")
    public ResponseEntity<CreateReviewResponse> createReview(
            @RequestBody CreateReviewRequest request
    ) {
        return ResponseEntity.status(HttpStatus.CREATED).body(reviewService.createReview(request));
    }

    // 2. 리뷰 단건 조회
    @GetMapping("/reviews/{reviewId}")
    public ResponseEntity<GetReviewResponse> getReview(@PathVariable Long reviewId) {
        GetReviewResponse response = reviewService.findOne(reviewId);
        return ResponseEntity.ok(response);
    }

    // 3. 특정 영화의 리뷰 전체 조회
    @GetMapping("/movies/{movieId}/reviews")
    public ResponseEntity<List<GetReviewResponse>> getReviews(
            @PathVariable Long movieId
    ) {
        return ResponseEntity.status(HttpStatus.OK).body(reviewService.findAllBymovie(movieId));
    }

    // 4. 리뷰 삭제
    @DeleteMapping("/reviews/{reviewId}")
    public ResponseEntity<Void> deleteReview(
            @PathVariable Long reviewId
    ) {
        reviewService.deleteReview(reviewId);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}