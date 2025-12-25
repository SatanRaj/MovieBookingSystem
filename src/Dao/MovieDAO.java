package Dao;

import java.util.List;
import model.Movie;

public interface MovieDAO {
    Movie findById(int id);
    List<Movie> findAll();
    void add(Movie movie);
    void update(Movie movie);
    void delete(int movieId);
    List<Movie> searchByTitleOrGenre(String term);
}
