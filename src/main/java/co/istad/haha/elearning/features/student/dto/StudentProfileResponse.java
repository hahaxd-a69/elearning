package co.istad.haha.elearning.features.student.dto;

public record StudentProfileResponse(
        String userId,
        String email,
        String firstName,
        String lastName,
        String university,
        String major,
        String biography,
        String phoneNumber,
        String githubLink,
        String facebookLink
) {
}
