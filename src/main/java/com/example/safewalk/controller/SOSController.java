package com.example.safewalk.controller;

import com.example.safewalk.model.SOSAlert;
import com.example.safewalk.repository.SOSRepository;

import jakarta.servlet.http.HttpSession;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/sos")
public class SOSController {

    private final SOSRepository sosRepository;

    public SOSController(SOSRepository sosRepository) {
        this.sosRepository = sosRepository;
    }

    public record SOSRequest(
            String location,
            String message,
            Long userId
    ) {}

    public record SOSResponse(
            Long id,
            String location,
            String message
    ) {}


    // CREATE SOS ALERT FOR AUTHENTICATED USER

    @PostMapping("/alert")
    public ResponseEntity<?> sendSOS(
            @RequestBody SOSRequest request,
            HttpSession session) {

        Object userIdObject = session.getAttribute("AUTH_USER_ID");

        if (!(userIdObject instanceof Long userId)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("message", "Please login first."));
        }

        if (request.location() == null ||
                request.location().isBlank() ||
                request.location().length() > 500) {

            return ResponseEntity.badRequest()
                    .body(Map.of("message", "Valid location is required."));
        }

        if (request.message() == null ||
                request.message().isBlank() ||
                request.message().length() > 1000) {

            return ResponseEntity.badRequest()
                    .body(Map.of("message", "Valid emergency message is required."));
        }

        SOSAlert alert = new SOSAlert();

        alert.setUserId(userId);
        alert.setLocation(request.location().trim());
        alert.setMessage(request.message().trim());

        SOSAlert savedAlert = sosRepository.save(alert);

        SOSResponse response = new SOSResponse(
                savedAlert.getId(),
                savedAlert.getLocation(),
                savedAlert.getMessage()
        );

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }


    // GET ONLY THE AUTHENTICATED USER'S SOS ALERTS

    @GetMapping("/all")
    public ResponseEntity<?> getAllAlerts(HttpSession session) {

        Object userIdObject = session.getAttribute("AUTH_USER_ID");

        if (!(userIdObject instanceof Long userId)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("message", "Please login first."));
        }

        List<SOSResponse> alerts = sosRepository.findByUserId(userId)
                .stream()
                .map(alert -> new SOSResponse(
                        alert.getId(),
                        alert.getLocation(),
                        alert.getMessage()
                ))
                .toList();

        return ResponseEntity.ok(alerts);
    }

}