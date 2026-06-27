package co.istad.haha.elearning.features.category;

import co.istad.haha.elearning.features.category.dto.CategoryRequest;
import co.istad.haha.elearning.features.category.dto.CategoryResponse;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface CategoryMapper {

    Category categoryRequestToCategory(CategoryRequest categoryRequest);

    CategoryResponse categoryToCategoryResponse(Category category);

}