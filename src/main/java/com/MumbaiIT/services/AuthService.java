package com.MumbaiIT.services;




import com.MumbaiIT.auth.AuthResponse;
import com.MumbaiIT.auth.LoginRequest;
import com.MumbaiIT.auth.RegisterRequest;
import com.MumbaiIT.entities.JobSeekerProfile;
import com.MumbaiIT.entities.Role;
import com.MumbaiIT.entities.User;
import com.MumbaiIT.repositories.JobSeekerProfileRepository;
import com.MumbaiIT.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final JobSeekerProfileRepository profileRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public void register(RegisterRequest request) {

        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new RuntimeException("Email already exists");
        }

        User user = new User();

        user.setFullName(request.getFullName());
        user.setEmail(request.getEmail());
        user.setPassword(
                passwordEncoder.encode(request.getPassword())
        );
        user.setPhone(request.getPhone());
        user.setRole(request.getRole());

        User savedUser = userRepository.save(user);

        if (savedUser.getRole() == Role.JOB_SEEKER) {

            JobSeekerProfile profile = new JobSeekerProfile();
            profile.setUser(savedUser);

            profileRepository.save(profile);
        }
    }

    public AuthResponse login(LoginRequest request) {

        User user = (User) userRepository
                .findByEmail(request.getEmail())
                .orElseThrow(() ->
                        new RuntimeException("Email not found"));

        if (!passwordEncoder.matches(
                request.getPassword(),
                user.getPassword())) {

            throw new RuntimeException("Invalid password");
        }

        String token =
                jwtService.generateToken(
                        user.getEmail()
                );

        return new AuthResponse(
                token,
                user.getEmail(),
                user.getRole().name()
        );
    }
}

