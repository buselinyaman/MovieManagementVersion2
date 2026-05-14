package dims.selin.backend.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ClassificationDTO {
    private long id;
    private LocalDateTime classificationDate;
    private CategoryDTO categoryDTO;
    private MovieDTO movieDTO;

    public ClassificationDTO(long id, CategoryDTO categoryDTO, MovieDTO movieDTO, LocalDateTime classificationDate) {
        this.id = id;
        this.categoryDTO = categoryDTO;
        this.movieDTO = movieDTO;
        this.classificationDate = classificationDate;
    }
}