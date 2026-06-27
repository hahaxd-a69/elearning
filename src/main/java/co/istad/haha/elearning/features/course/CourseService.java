package co.istad.haha.elearning.features.course;

import co.istad.haha.elearning.features.course.dto.CourseResponse;
import co.istad.haha.elearning.features.course.dto.CreateCourseRequest;

public interface CourseService {
    CourseResponse createCourse(CreateCourseRequest createCourseRequest);

}