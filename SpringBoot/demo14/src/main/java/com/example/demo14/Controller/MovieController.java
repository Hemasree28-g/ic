package com.example.demo14.Controller;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.*;

@RestController
public class MovieController {
    @GetMapping("/movies")
    public String getAllMovies() {
        return "Displaying all movies";
    }
    @GetMapping("/movies/{id}")
    public String getMovieById(@PathVariable int id) {
        return "Movie ID: " + id;
    }

    @GetMapping("/movies/search")
    public String searchByGenre(@RequestParam String genre) {
        return "Movie Genre: " + genre;
    }
    @PostMapping("/movies")
    public String addMovie(@RequestBody String movie) {
        return "Movie added successfully: " + movie;
    }
    @PutMapping("/movies/{id}")
    public String updateMovie(
            @PathVariable int id,
            @RequestBody String movie) {

        return "Movie ID: " + id +
               " updated successfully: " + movie;
    }
    @DeleteMapping("/movies/{id}")
    public String deleteMovie(@PathVariable int id) {
        return "Movie ID: " + id + " deleted successfully";
    }
}