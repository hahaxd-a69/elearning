package co.istad.haha.elearning.features.student;

import co.istad.haha.elearning.config.props.KeycloakAdminClientProps;
import co.istad.haha.elearning.features.student.dto.StudentProfileResponse;
import co.istad.haha.elearning.features.student.dto.UpdateStudentProfileRequest;
import co.istad.haha.elearning.security.AuthUtils;
import lombok.RequiredArgsConstructor;
import org.keycloak.admin.client.Keycloak;
import org.keycloak.admin.client.resource.UserResource;
import org.keycloak.representations.idm.UserRepresentation;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class StudentProfileServiceImpl implements StudentProfileService {

    private final Keycloak keycloak;
    private final KeycloakAdminClientProps keycloakAdminClientProps;
    private final StudentProfileRepository studentProfileRepository;
    private final StudentProfileMapper studentProfileMapper;

    @Override
    @Transactional
    public StudentProfileResponse me() {
        String userId = AuthUtils.extractUserId();
        UserRepresentation keycloakUser = fetchKeycloakUser(userId);
        StudentProfile studentProfile = getOrCreate(userId);
        return studentProfileMapper.toStudentProfileResponse(studentProfile, keycloakUser);
    }

    @Override
    @Transactional
    public StudentProfileResponse updateProfile(UpdateStudentProfileRequest updateStudentProfileRequest) {
        String userId = AuthUtils.extractUserId();
        UserResource userResource = keycloak.realm(keycloakAdminClientProps.getRealm())
                .users()
                .get(userId);
        UserRepresentation keycloakUser = userResource.toRepresentation();

        if (updateStudentProfileRequest.firstName() != null) {
            keycloakUser.setFirstName(updateStudentProfileRequest.firstName());
        }
        if (updateStudentProfileRequest.lastName() != null) {
            keycloakUser.setLastName(updateStudentProfileRequest.lastName());
        }
        if (updateStudentProfileRequest.firstName() != null || updateStudentProfileRequest.lastName() != null) {
            userResource.update(keycloakUser);
        }

        StudentProfile studentProfile = getOrCreate(userId);
        studentProfileMapper.mapUpdateStudentProfileRequestToStudentProfile(updateStudentProfileRequest, studentProfile);
        studentProfile = studentProfileRepository.save(studentProfile);

        return studentProfileMapper.toStudentProfileResponse(studentProfile, keycloakUser);
    }

    private UserRepresentation fetchKeycloakUser(String userId) {
        return keycloak.realm(keycloakAdminClientProps.getRealm())
                .users()
                .get(userId)
                .toRepresentation();
    }

    private StudentProfile getOrCreate(String userId) {
        return studentProfileRepository.findById(userId)
                .orElseGet(() -> studentProfileRepository.save(new StudentProfile(userId)));
    }

}
