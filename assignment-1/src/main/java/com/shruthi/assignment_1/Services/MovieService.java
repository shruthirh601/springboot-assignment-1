package com.shruthi.assignment_1.Services;

import com.shruthi.assignment_1.Model.Movie;
import com.shruthi.assignment_1.Repositories.MovieRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
;

@Service
public class MovieService {

    @Autowired
    private final MovieRepository movieRepository;

    public MovieService(MovieRepository movieRepository) {
        this.movieRepository = movieRepository;
    }

    public List<Movie> getAllMovies(String sortBy, Double minRating) {
        List<Movie> moviesList;
        if(minRating != null) {
            moviesList = movieRepository.findByRatingGreaterThanEqual(minRating);
        }
        else
            moviesList = movieRepository.findAll();
        return moviesList;
    }

    public Movie getMovieById(Long id) {
        return movieRepository.findById(id).orElseThrow(() -> new RuntimeException("Movie with id " + id + " not found"));
    }

}
