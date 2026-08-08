package co.istad.haha.elearning.features.student.dto;

import jakarta.validation.constraints.Size;

public record UpdateStudentProfileRequest(
        @Size(max = 255)
        String firstName,
        @Size(max = 255)
        String lastName,
        @Size(max = 255)
        String university,
        @Size(max = 255)
        String major,
        @Size(max = 2000)
        String biography,
        @Size(max = 50)
        String phoneNumber,
        @Size(max = 255)
        String githubLink,
        @Size(max = 255)
        String facebookLink
) {
}
