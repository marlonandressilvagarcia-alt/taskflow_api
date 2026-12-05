package com.taskflow.api.service;

import com.taskflow.api.dto.AuthResponseDTO;
import com.taskflow.api.dto.LoginRequestDTO;
import com.taskflow.api.dto.RegisterRequestDTO;
import com.taskflow.api.exception.DuplicateResourceException;
import com.taskflow.api.exception.ResourceNotFoundException;
import com.taskflow.api.model.User;
import com.taskflow.api.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final JwtService jwtService;

    public AuthService(UserRepository userRepository, JwtService jwtService) {
        this.userRepository = userRepository;
        this.jwtService = jwtService;
    }

    public AuthResponseDTO login(LoginRequestDTO request) {
        User user = userRepository.findByEmail(request.email())
                .orElseThrow(() -> new ResourceNotFoundException("Credenciales inválidas"));

        if (!user.getPassword().equals(request.password())) {
            throw new IllegalArgumentException("Credenciales inválidas");
        }

        String token = jwtService.generateToken(user.getEmail(), user.getRole());
        return new AuthResponseDTO(token);
    }

    public AuthResponseDTO register(RegisterRequestDTO request) {
        if (userRepository.findByEmail(request.email()).isPresent()) {
            throw new DuplicateResourceException("Ya existe un usuario registrado con el correo: " + request.email());
        }

        if (userRepository.findByUsername(request.username()).isPresent()) {
            throw new DuplicateResourceException("Ya existe un usuario registrado con el username: " + request.username());
        }

        String normalizedRole = request.role().trim().toUpperCase();
        if (!normalizedRole.startsWith("ROLE_")) {
            normalizedRole = "ROLE_" + normalizedRole;
        }

        if (!normalizedRole.equals("ROLE_USER") && !normalizedRole.equals("ROLE_ADMIN")) {
            throw new IllegalArgumentException("Rol no válido. Use ROLE_USER o ROLE_ADMIN");
        }

        User newUser = new User(
                request.username().trim(),
                request.email(),
                request.password(),
                normalizedRole
        );

        userRepository.save(newUser);

        String token = jwtService.generateToken(newUser.getEmail(), newUser.getRole());
        return new AuthResponseDTO(token);
    }
}