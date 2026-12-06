package com.example.safewalk.controller;

import com.example.safewalk.model.User;
import com.example.safewalk.repository.UserRepository;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/user")
public class UserController {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserController(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder) {

        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public record RegisterRequest(
            String name,
            String email,
            String password,
            String phone) {
    }

    public record LoginRequest(
            String email,
            String password) {
    }

    public record UserResponse(
            Long id,
            String name,
            String email,
            String phone) {
    }


    // REGISTER

    @PostMapping("/register")
    public ResponseEntity<?> registerUser(
            @RequestBody RegisterRequest request) {

        if (request.name() == null ||
                request.email() == null ||
                request.password() == null ||
                request.phone() == null) {

            return ResponseEntity.badRequest()
                    .body(Map.of("message", "All fields are required."));
        }

        String name = request.name().trim();
        String email = request.email().trim().toLowerCase(Locale.ROOT);
        String password = request.password();
        String phone = request.phone().trim();

        if (name.isEmpty() || name.length() > 100) {

            return ResponseEntity.badRequest()
                    .body(Map.of("message", "Enter a valid name."));
        }

        if (!email.matches("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$")) {

            return ResponseEntity.badRequest()
                    .body(Map.of("message", "Enter a valid email address."));
        }

        if (userRepository.existsByEmailIgnoreCase(email)) {

            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body(Map.of("message", "Email is already registered."));
        }

        if (password.length() < 12 ||
                password.length() > 64 ||
                password.getBytes(StandardCharsets.UTF_8).length > 72 ||
                !password.matches(".*[A-Z].*") ||
                !password.matches(".*[a-z].*") ||
                !password.matches(".*[0-9].*") ||
                !password.matches(".*[^a-zA-Z0-9].*")) {

            return ResponseEntity.badRequest()
                    .body(Map.of(
                            "message",
                            "Password must contain 12-64 characters, uppercase, lowercase, number and special character."
                    ));
        }

        if (!phone.matches("^\\+?[0-9]{10,15}$")) {

            return ResponseEntity.badRequest()
                    .body(Map.of("message", "Enter a valid phone number."));
        }

        User newUser = new User();

        newUser.setName(name);
        newUser.setEmail(email);
        newUser.setPassword(passwordEncoder.encode(password));
        newUser.setPhone(phone);

        User savedUser = userRepository.save(newUser);

        UserResponse response = new UserResponse(
                savedUser.getId(),
                savedUser.getName(),
                savedUser.getEmail(),
                savedUser.getPhone()
        );

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }


    // LOGIN AND CREATE SESSION

    @PostMapping("/login")
    public ResponseEntity<?> loginUser(
            @RequestBody LoginRequest request,
            HttpServletRequest servletRequest) {

        if (request.email() == null ||
                request.password() == null ||
                request.email().isBlank() ||
                request.password().isEmpty()) {

            return ResponseEntity.badRequest()
                    .body(Map.of("message", "Email and password are required."));
        }

        String email = request.email().trim().toLowerCase(Locale.ROOT);
        String rawPassword = request.password();

        Optional<User> optionalUser =
                userRepository.findByEmailIgnoreCase(email);

        if (optionalUser.isEmpty()) {

            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("message", "Invalid email or password."));
        }

        User existingUser = optionalUser.get();

        String storedPassword = existingUser.getPassword();

        boolean passwordMatches;

        // Verify BCrypt password

        if (storedPassword.startsWith("$2a$") ||
                storedPassword.startsWith("$2b$") ||
                storedPassword.startsWith("$2y$")) {

            passwordMatches =
                    passwordEncoder.matches(rawPassword, storedPassword);

        } else {

            // Legacy plaintext password migration

            passwordMatches = MessageDigest.isEqual(
                    rawPassword.getBytes(StandardCharsets.UTF_8),
                    storedPassword.getBytes(StandardCharsets.UTF_8)
            );

            if (passwordMatches) {

                existingUser.setPassword(
                        passwordEncoder.encode(rawPassword)
                );

                userRepository.save(existingUser);
            }
        }

        if (!passwordMatches) {

            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("message", "Invalid email or password."));
        }


        // Invalidate an existing session before creating a new one

        HttpSession oldSession = servletRequest.getSession(false);

        if (oldSession != null) {
            oldSession.invalidate();
        }


        // Create a fresh authenticated session

        HttpSession session = servletRequest.getSession(true);

        session.setAttribute("AUTH_USER_ID", existingUser.getId());

        session.setAttribute("AUTH_USER_NAME", existingUser.getName());

        session.setMaxInactiveInterval(30 * 60);


        UserResponse response = new UserResponse(
                existingUser.getId(),
                existingUser.getName(),
                existingUser.getEmail(),
                existingUser.getPhone()
        );

        return ResponseEntity.ok(response);
    }


    // GET CURRENT LOGGED-IN USER

    @GetMapping("/me")
    public ResponseEntity<?> getCurrentUser(HttpSession session) {

        Object userIdObject = session.getAttribute("AUTH_USER_ID");

        if (!(userIdObject instanceof Long userId)) {

            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("message", "Please login first."));
        }

        Optional<User> optionalUser = userRepository.findById(userId);

        if (optionalUser.isEmpty()) {

            session.invalidate();

            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("message", "User account not found."));
        }

        User user = optionalUser.get();

        UserResponse response = new UserResponse(
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.getPhone()
        );

        return ResponseEntity.ok(response);
    }


    // LOGOUT AND INVALIDATE SESSION

    @PostMapping("/logout")
    public ResponseEntity<?> logout(HttpServletRequest request) {

        HttpSession session = request.getSession(false);

        if (session != null) {
            session.invalidate();
        }

        return ResponseEntity.noContent().build();
    }

}