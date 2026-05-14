package dims.selin.backend.model;

import dims.selin.backend.dtos.CategoryDTO;
import dims.selin.backend.dtos.ClassificationDTO;
import dims.selin.backend.dtos.MovieDTO;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Classification {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(name="classification_date")
    private LocalDateTime classificationDate;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "category_id")
    private Category category;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "movie_id")
    private Movie movie;

    public ClassificationDTO viewAsClassificationDTO() {
        return new ClassificationDTO(id, new CategoryDTO(category.getId(), category.getName()), new MovieDTO(movie.getId(), movie.getTitle(), movie.getDirector(), movie.getYear(), movie.getPosterPath()), classificationDate);
    }

    public Classification(ClassificationDTO classificationDTO) {
        this.id = classificationDTO.getId();
        this.classificationDate = classificationDTO.getClassificationDate();
        this.category = null;
        this.movie = null;
    }

    public ClassificationDTO viewAsCategoryDTO() {
        return new ClassificationDTO(id, new CategoryDTO(category.getId(), category.getName()), new MovieDTO(movie.getId(), movie.getTitle(), movie.getDirector(), movie.getYear(), movie.getPosterPath()), classificationDate);
    }
}