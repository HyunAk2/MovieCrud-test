package com.example.movie.service;

import com.example.movie.dto.CreateReviewRequest;
import com.example.movie.dto.CreateReviewResponse;
import com.example.movie.dto.GetReviewResponse;
import com.example.movie.entity.Movie;
import com.example.movie.entity.Review;
import com.example.movie.exception.MovieNotFoundException;
import com.example.movie.repository.MovieRepository;
import com.example.movie.repository.ReviewRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ReviewService {

    private final ReviewRepository reviewRepository;
    private final MovieRepository movieRepository;

    @Transactional
    public CreateReviewResponse createReview(CreateReviewRequest request) {
        Movie movie = movieRepository.findById(request.getMovieId()).orElseThrow(
                () -> new MovieNotFoundException("없는 영화입니다.")
        );

        Review review = new Review(request.getContent(), movie);
        Review savedReview = reviewRepository.save(review);

        return new CreateReviewResponse(
                savedReview.getId(),
                savedReview.getContent(),
                movie.getId()
        );
    }

    @Transactional(readOnly = true)
    public List<GetReviewResponse> findAllBymovie(Long movieId){

        if (!movieRepository.existsById(movieId)) {
            throw new MovieNotFoundException("없는 영화입니다.");
        }

        // 해당 영화 ID로 작성된 리뷰 목록을 DB에서 조회
        List<Review> reviews = reviewRepository.findByMovieId(movieId);

        List<GetReviewResponse> dtos = new ArrayList<>();
        for (Review review : reviews) {
            dtos.add(
                    new GetReviewResponse(
                            review.getId(),
                            review.getContent()
                    )
            );
        }
        return dtos;

    }

    @Transactional(readOnly = true)
    public GetReviewResponse findOne(Long reviewId) {
        Review review = reviewRepository.findById(reviewId).orElseThrow(
                () -> new IllegalArgumentException("없는 리뷰입니다.")
        );

        return new GetReviewResponse(
                review.getId(),
                review.getContent()
        );
    }

    @Transactional
    public void deleteReview(Long reviewId){
        Review review = reviewRepository.findById(reviewId).orElseThrow(
                () -> new IllegalArgumentException("없는 리뷰입니다")
        );

        reviewRepository.deleteById(reviewId);
    }

}
