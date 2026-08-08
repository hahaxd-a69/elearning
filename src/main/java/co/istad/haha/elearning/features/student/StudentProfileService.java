package co.istad.haha.elearning.features.student;

import co.istad.haha.elearning.features.student.dto.StudentProfileResponse;
import co.istad.haha.elearning.features.student.dto.UpdateStudentProfileRequest;

public interface StudentProfileService {

    StudentProfileResponse me();

    StudentProfileResponse updateProfile(UpdateStudentProfileRequest updateStudentProfileRequest);

}
