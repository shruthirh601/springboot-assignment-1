package com.shruthi.assignment_1.Controllers;


import com.shruthi.assignment_1.Model.Movie;
import com.shruthi.assignment_1.Services.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.Set;
//controller which handles all the endpoints where logged in users can view, add to and delete from their watchlist
@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/watchlist")
    public Set<Movie> getWatchlist() {
        return userService.getWatchlist();
    }

    @PostMapping("/watchlist/{movieId}")
    public String addMovie(@PathVariable Long movieId) {
        userService.addToWatchlist(movieId);
        return "Movie added to watchlist";
    }

    @DeleteMapping("/watchlist/{movieId}")
    public String removeMovie(@PathVariable Long movieId) {
        userService.removeFromWatchlist(movieId);
        return "Movie removed from watchlist";
    }
}
