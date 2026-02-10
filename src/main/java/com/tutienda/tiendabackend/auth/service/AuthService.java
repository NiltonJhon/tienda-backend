package com.tutienda.tiendabackend.auth.service;

import com.tutienda.tiendabackend.auth.dto.RegisterRequest;
import com.tutienda.tiendabackend.security.jwt.JwtService;
import com.tutienda.tiendabackend.user.entity.Role;
import com.tutienda.tiendabackend.user.entity.User;
import com.tutienda.tiendabackend.user.repository.RoleRepository;
import com.tutienda.tiendabackend.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public void register(RegisterRequest request) {

        Role clientRole = roleRepository.findByName("CLIENTE")
                .orElseThrow(() -> new RuntimeException("Rol CLIENTE no existe"));

        User user = new User();
        user.setFullName(request.getFullName());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setCreatedAt(LocalDateTime.now());
        user.setRoles(Set.of(clientRole));

        userRepository.save(user);
    }
    public String login(String email, String password) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        if (!passwordEncoder.matches(password, user.getPassword())) {
            throw new RuntimeException("Credenciales incorrectas");
        }

        return jwtService.generateToken(user.getEmail());
    }
}

