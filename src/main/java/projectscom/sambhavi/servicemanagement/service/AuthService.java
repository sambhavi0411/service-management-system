package projectscom.sambhavi.servicemanagement.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import projectscom.sambhavi.servicemanagement.config.JwtUtil;

import java.util.Map;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final JwtUtil jwtUtil;

    public Map<String, String> login(String username, String password) {

        if (!"admin".equals(username) || !"admin123".equals(password)) {
            throw new RuntimeException("Bad credentials");
        }

        String token = jwtUtil.generateToken(username);

        return Map.of("token", token);
    }
}