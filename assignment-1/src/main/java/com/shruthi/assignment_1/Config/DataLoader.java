package com.shruthi.assignment_1.Config;

import com.shruthi.assignment_1.Model.Movie;
import com.shruthi.assignment_1.Repositories.MovieRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;

@Configuration
public class DataLoader {
    //to populate movies database with the movie data from movies.csv
    @Bean
    CommandLineRunner storeMoviesIntoDB(MovieRepository movieRepository) {
        return args -> {
            try (var is = getClass().getResourceAsStream("/movies.csv")) {
                if (is == null) {
                    throw new RuntimeException("movies.csv not found in resources folder");
                }

                var reader = new BufferedReader(new InputStreamReader(is, StandardCharsets.UTF_8));
                reader.lines().skip(1).forEach(line -> {
                    String[] parts = line.split(",");
                    if (parts.length >= 6) {
                        Movie movie = new Movie();
                        movie.setFilm(parts[0].trim());
                        movie.setGenre(parts[1].trim());
                        movie.setStudio(parts[2].trim());
                        movie.setRating(Integer.parseInt(parts[3].trim()));
                        movie.setRelease_year(Integer.parseInt(parts[4].trim()));
                        movie.setPosterUrl(parts[5].trim());
                        movieRepository.save(movie);
                    }
                });
            }
        };
    }
}

