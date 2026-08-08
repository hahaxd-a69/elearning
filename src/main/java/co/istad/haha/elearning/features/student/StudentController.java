package co.istad.haha.elearning.features.student;

import co.istad.haha.elearning.features.student.dto.StudentProfileResponse;
import co.istad.haha.elearning.features.student.dto.UpdateStudentProfileRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/students")
@RequiredArgsConstructor
public class StudentController {

    private final StudentProfileService studentProfileService;

    @PreAuthorize("hasAnyRole('STUDENT', 'ADMIN')")
    @GetMapping("/me")
    public StudentProfileResponse me() {
        return studentProfileService.me();
    }

    @PreAuthorize("hasAnyRole('STUDENT', 'ADMIN')")
    @PatchMapping
    public StudentProfileResponse updateProfile(
            @Valid @RequestBody UpdateStudentProfileRequest updateStudentProfileRequest
    ) {
        return studentProfileService.updateProfile(updateStudentProfileRequest);
    }

}
