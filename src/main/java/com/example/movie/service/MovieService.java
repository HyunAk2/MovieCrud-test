package com.example.movie.service;


import com.example.movie.dto.*;
import com.example.movie.entity.Movie;
import com.example.movie.repository.MovieRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor



public class MovieService {
    private final MovieRepository movieRepository;

    @Transactional
    public CreateMovieResponse save(CreateMovieRequest request) {
        Movie movie = new Movie(  request.getTitle());


        Movie saveMovie = movieRepository.save(movie);
        return new CreateMovieResponse(
                saveMovie.getId(),
                saveMovie.getTitle()



        );
    }

    @Transactional(readOnly = true)
    public List<GetMovieResponse> getAll() {
        List<Movie> movies = movieRepository.findAll();
        List<GetMovieResponse> dtos = new ArrayList<>();

        for (Movie movie : movies) {
            GetMovieResponse dto = new GetMovieResponse(
                    movie.getId(),
                    movie.getTitle()
            );
            dtos.add(dto);
        }
        return dtos;
    }
    @Transactional(readOnly = true)
    public GetMovieResponse getOne(Long userId) {
        Movie movie = movieRepository.findById(userId).orElseThrow(
                () -> new IllegalStateException("존재하지 않는 영화입니다.")
        );
        return new GetMovieResponse(
                movie.getId(),
                movie.getTitle()
        );
    }
    @Transactional
    public void delete(Long userId) {
        boolean existence = movieRepository.existsById(userId);
        if (!existence) {
            throw new IllegalStateException("존재하지 않는 영화입니다.");
        }

        movieRepository.deleteById(userId);
    }

    public updateMovieResponse update(Long memberId, updateMovieRequest request) {

        Movie movie = movieRepository.findById(memberId)
                .orElseThrow(() -> new IllegalStateException("존재하지 않는 영화입니다."));

        movie.update(request.getTitle());


        return new updateMovieResponse(
                movie.getId(),
                movie.getTitle()
        );
    }


}
