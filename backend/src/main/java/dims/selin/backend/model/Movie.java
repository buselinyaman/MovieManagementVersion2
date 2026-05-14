package dims.selin.backend.model;

import dims.selin.backend.dtos.MovieDTO;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Movie {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(length = 64)
    private String title;

    @Column(length = 64)
    private String director;

    private Integer year;

    @Column(length = 255)
    private String posterPath;

    @OneToMany(mappedBy = "movie", cascade = CascadeType.ALL)
    private List<Classification> classifications;

    public Movie(MovieDTO movieDTO) {
        this.id = movieDTO.getId();
        this.title = movieDTO.getTitle();
        this.director = movieDTO.getDirector();
        this.year = movieDTO.getYear();
        this.posterPath = movieDTO.getPosterPath();
    }

    public MovieDTO viewAsMovieDTO() {
        return new MovieDTO(id, title, director, year, posterPath);
    }
}