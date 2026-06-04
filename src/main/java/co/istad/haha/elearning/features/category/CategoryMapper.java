package co.istad.haha.elearning.features.category;

import org.springframework.stereotype.Component;

@Component
public class CategoryMapper {

    public Category fromRequest(CategoryRequest request) {
        Category category = new Category();
        category.setName(request.name());
        category.setIcon(request.icon());
        return category;
    }

    public CategoryResponse toResponse(Category category) {
        return new CategoryResponse(
                category.getId(),
                category.getName(),
                category.getIcon()
        );
    }

    public void updateFromRequest(CategoryRequest request, Category category) {
        category.setName(request.name());
        category.setIcon(request.icon());
    }
}