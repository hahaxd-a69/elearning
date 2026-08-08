package co.istad.haha.elearning.features.instructor;


import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/instructor-profiles")
@RequiredArgsConstructor
public class InstructorProfileController {

    @PostMapping
    public void postProfile() {

    }

}
