package dims.selin.backend.service;

import dims.selin.backend.dtos.CategoryDTO;
import dims.selin.backend.dtos.ClassificationDTO;
import dims.selin.backend.dtos.MovieDTO;
import dims.selin.backend.exception.ErrorMessages;
import dims.selin.backend.exception.ResourceAlreadyExistsException;
import dims.selin.backend.exception.ResourceNotFoundException;
import dims.selin.backend.model.Classification;
import dims.selin.backend.repository.CategoryRepository;
import dims.selin.backend.repository.ClassificationRepository;
import dims.selin.backend.repository.MovieRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClassificationServiceImpl implements ClassificationService {
    private final ClassificationRepository classificationRepository;
    private final CategoryRepository categoryRepository;
    private final MovieRepository movieRepository;

    public ClassificationServiceImpl(ClassificationRepository classificationRepository, CategoryRepository categoryRepository, MovieRepository movieRepository) {
        this.classificationRepository = classificationRepository;
        this.categoryRepository = categoryRepository;
        this.movieRepository = movieRepository;
    }

    public ClassificationDTO getClassificationById(Long id) {
        Classification c = classificationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(ErrorMessages.ERROR_CLASSIFICATION_NOT_FOUND + ": " + id));

        CategoryDTO categoryDTO = new CategoryDTO(c.getCategory().getId(), c.getCategory().getName());

        MovieDTO movieDTO = new MovieDTO(
                c.getMovie().getId(),
                c.getMovie().getTitle(),
                c.getMovie().getDirector(),
                c.getMovie().getYear(),
                c.getMovie().getPosterPath()
        );

        ClassificationDTO classificationDTO =
                new ClassificationDTO(
                        c.getId(),
                        categoryDTO,
                        movieDTO,
                        c.getClassificationDate()
                );

        return classificationDTO;
    }

    public List<ClassificationDTO> getAlClassifications() {
        return classificationRepository.findAll().stream().map(Classification::viewAsClassificationDTO).toList();
    }

    public ClassificationDTO createClassification(Classification classification) {
        if (classificationRepository.findById(classification.getId()).isPresent()) {
            throw new ResourceAlreadyExistsException(ErrorMessages.ERROR_CLASSIFICATION_ALREADY_EXIST + ": " + classification.getId());
        }
        return classificationRepository.save(classification).viewAsClassificationDTO();
    }

    public ClassificationDTO updateClassification(Long id, Classification classification) {
        classificationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(ErrorMessages.ERROR_CLASSIFICATION_NOT_FOUND + ": " + id));

        classification.setId(id);

        return classificationRepository.save(classification).viewAsClassificationDTO();
    }

    public void deleteClassification(Long id) {
        classificationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(ErrorMessages.ERROR_CLASSIFICATION_NOT_FOUND + ": " + id));

        classificationRepository.deleteById(id);
    }
}