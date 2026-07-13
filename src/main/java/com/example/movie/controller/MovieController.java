package com.example.movie.controller;

import com.example.movie.dto.*;
import com.example.movie.service.MovieService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class MovieController {
    private final MovieService movieService;


    @PostMapping("/movies")
    public ResponseEntity<CreateMovieResponse>create(@RequestBody CreateMovieRequest request){
        CreateMovieResponse result = movieService.save(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(result);
    }

    @GetMapping("/movies")
    public ResponseEntity<List<GetMovieResponse>>getAll(){
        List<GetMovieResponse> result = movieService.getAll();
        return ResponseEntity.status(HttpStatus.OK).body(result);
    }
    @GetMapping("/movies/{moviesId}")
    public ResponseEntity<GetMovieResponse> getOne(@PathVariable Long moviesId) {
        GetMovieResponse result = movieService.getOne(moviesId);
        return ResponseEntity.status(HttpStatus.OK).body(result);
    }

    @PutMapping("/movies/{moviesId}")
    public ResponseEntity<updateMovieResponse> update(
            @PathVariable Long moviesId,
            @RequestBody updateMovieRequest request

    ) {
        updateMovieResponse result = movieService.update(moviesId, request);
        return ResponseEntity.status(HttpStatus.OK).body(result);
    }


    @DeleteMapping("/movies/{moviesId}")
    public ResponseEntity<Void> delete(@PathVariable Long moviesId){
        movieService.delete(moviesId);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}
