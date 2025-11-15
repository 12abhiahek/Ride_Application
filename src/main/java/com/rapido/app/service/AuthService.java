package com.rapido.app.service;

import com.rapido.app.dto.RegisterRequest;
import com.rapido.app.entity.Driver;
import com.rapido.app.entity.User;
import com.rapido.app.enums.Role;
import com.rapido.app.repository.DriverRepository;
import com.rapido.app.repository.UserRepository;
import com.rapido.app.security.JwtTokenProvider;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final UserRepository userRepository;
    private final DriverRepository driverRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authManager;
    private final JwtTokenProvider jwt;

    public User register(RegisterRequest req) {
        if (userRepository.existsByEmail(req.getEmail())) {
            throw new IllegalArgumentException("Email already in use");
        }
        User user = User.builder()
                .name(req.getName())
                .email(req.getEmail())
                .password(passwordEncoder.encode(req.getPassword()))
                .role(req.getRole())
                .build();
        userRepository.save(user);

        if (req.getRole() == Role.DRIVER) {
            Driver d = Driver.builder()
                    .user(user)
                    .available(false)
                    .latitude(0)
                    .longitude(0)
                    .vehicleType("BIKE")
                    .build();
            driverRepository.save(d);
        }
        return user;
    }

    public String login(String email, String rawPassword) {
        var auth = authManager.authenticate(new UsernamePasswordAuthenticationToken(email, rawPassword));

        List<String> roles=auth.getAuthorities().stream().map(a-> a.getAuthority()).collect(Collectors.toList());

        return jwt.generateToken(auth.getName(), auth.getAuthorities());
    }
}
