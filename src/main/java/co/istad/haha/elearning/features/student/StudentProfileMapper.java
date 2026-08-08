package co.istad.haha.elearning.features.student;

import co.istad.haha.elearning.features.student.dto.StudentProfileResponse;
import co.istad.haha.elearning.features.student.dto.UpdateStudentProfileRequest;
import org.keycloak.representations.idm.UserRepresentation;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring")
public abstract class StudentProfileMapper {

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    abstract void mapUpdateStudentProfileRequestToStudentProfile(
            UpdateStudentProfileRequest updateStudentProfileRequest,
            @MappingTarget StudentProfile studentProfile
    );


    public StudentProfileResponse toStudentProfileResponse(
            StudentProfile studentProfile,
            UserRepresentation keycloakUser
    ) {
        return new StudentProfileResponse(
                studentProfile.getUserId(),
                keycloakUser.getEmail(),
                keycloakUser.getFirstName(),
                keycloakUser.getLastName(),
                studentProfile.getUniversity(),
                studentProfile.getMajor(),
                studentProfile.getBiography(),
                studentProfile.getPhoneNumber(),
                studentProfile.getGithubLink(),
                studentProfile.getFacebookLink()
        );
    }

}
