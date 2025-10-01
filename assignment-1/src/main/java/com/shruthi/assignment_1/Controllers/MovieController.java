package com.shruthi.assignment_1.Controllers;

import com.shruthi.assignment_1.Model.Movie;
import com.shruthi.assignment_1.Services.MovieService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

// users can hit this endpoint to view all the movies available to be added to watchlist
@RestController
@RequestMapping("/api/movies")
public class MovieController {

    private final MovieService movieService;

    public MovieController(MovieService movieService) {
        this.movieService = movieService;
    }

    @GetMapping("/all")
    public List<Movie> getMovies(@RequestParam(required = false) String sortBy,
                                 @RequestParam(required = false) Double minRating) {
        return movieService.getAllMovies(sortBy, minRating);
    }
}
