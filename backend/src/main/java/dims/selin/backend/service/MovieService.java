package dims.selin.backend.service;

import dims.selin.backend.dtos.MovieDTO;
import dims.selin.backend.model.Movie;

import java.util.List;

public interface MovieService {
    List<MovieDTO> getAlMovies();

    MovieDTO getMovieById(Long id);

    MovieDTO createMovie(Movie movie);

    MovieDTO updateMovie(Long id, Movie movie);

    void deleteMovie(Long id);
}