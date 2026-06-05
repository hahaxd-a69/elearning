package co.istad.haha.elearning.features.category;

import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface CategoryMapper {

    Category fromRequest(CategoryRequest request);

    CategoryResponse toResponse(Category category);

    void updateFromRequest(CategoryRequest request, @MappingTarget Category category);
}