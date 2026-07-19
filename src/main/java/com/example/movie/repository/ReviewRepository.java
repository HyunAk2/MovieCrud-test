package com.example.movie.repository;

import com.example.movie.entity.Review;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ReviewRepository extends JpaRepository<Review,Long> {
    List<Review> findByMovieId(Long movieId);
}
