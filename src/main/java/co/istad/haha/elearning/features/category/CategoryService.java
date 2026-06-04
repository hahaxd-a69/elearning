package co.istad.haha.elearning.features.category;

import org.springframework.data.domain.Page;

public interface CategoryService {
    CategoryResponse create(CategoryRequest request);
    Page<CategoryResponse> findAll(int page, int size, String sortBy, String sortDir);
    CategoryResponse findById(Integer id);
    CategoryResponse update(Integer id, CategoryRequest request);
    void delete(Integer id);
}