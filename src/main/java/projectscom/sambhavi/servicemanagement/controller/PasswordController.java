package projectscom.sambhavi.servicemanagement.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class PasswordController {

    private final PasswordEncoder passwordEncoder;

    @GetMapping("/encode")
    public String encode() {
        return passwordEncoder.encode("admin123");
    }
}