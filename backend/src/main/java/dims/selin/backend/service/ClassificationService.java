package dims.selin.backend.service;

import dims.selin.backend.dtos.ClassificationDTO;
import dims.selin.backend.model.Classification;

import java.util.List;

public interface ClassificationService {
    List<ClassificationDTO> getAlClassifications();

    ClassificationDTO getClassificationById(Long id);

    ClassificationDTO createClassification(Classification classification);

    ClassificationDTO updateClassification(Long id, Classification classification);

    void deleteClassification(Long id);
}