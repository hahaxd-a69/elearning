package co.istad.haha.elearning.features.course;

import co.istad.haha.elearning.features.category.Category;
import co.istad.haha.elearning.features.category.CategoryRepository;
import co.istad.haha.elearning.features.course.dto.CourseResponse;
import co.istad.haha.elearning.features.course.dto.CreateCourseRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
@Service
@Slf4j
@RequiredArgsConstructor
public class CourseServiceImpl implements CourseService{

    private final CourseRepository courseRepository;
    private final CategoryRepository categoryRepository;
    private final CourseMapper courseMapper;


    @Override
    public CourseResponse createCourse(CreateCourseRequest createCourseRequest) {
        // TODO: write your logic
        // Validate slug
        if (courseRepository.existsBySlug(createCourseRequest.slug())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "Slug has already been used");
        }

        Category category = categoryRepository.findById(createCourseRequest.categoryId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "Category has not been found"));

        Course course = courseMapper
                .mapCreateCourseRequestToCourse(createCourseRequest);

        course.setCategory(category);
        course.setCountRating(0);
        course.setStarRating(0F);
        course.setIsDeleted(false);
        course.setIsPublished(false);


        course = courseRepository.save(course);

        return courseMapper.mapCourseToCourseResponse(course);
    }

}