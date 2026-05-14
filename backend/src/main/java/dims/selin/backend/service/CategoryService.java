package dims.selin.backend.service;

import dims.selin.backend.dtos.CategoryDTO;
import dims.selin.backend.model.Category;

import java.util.List;

public interface CategoryService {
    List<CategoryDTO> getAlCategories();

    CategoryDTO getCategoryById(Long id);

    CategoryDTO createCategory(Category category);

    CategoryDTO updateCategory(Long id, Category category);

    void deleteCategory(Long id);
}