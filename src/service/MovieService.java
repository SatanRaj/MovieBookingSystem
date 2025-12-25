package service;

import java.util.List;
import model.Movie;
import exception.InvalidMovieException;

public interface MovieService {
    List<Movie> listAllMovies();
    Movie getMovieById(int id) throws InvalidMovieException;
    void addMovie(Movie movie);
    void updateMovie(Movie movie) throws InvalidMovieException;
    void deleteMovie(int id) throws InvalidMovieException;
    List<Movie> searchMovies(String term);
}
