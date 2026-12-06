package com.example.safewalk.controller;

import com.example.safewalk.model.Contact;
import com.example.safewalk.repository.ContactRepository;

import jakarta.servlet.http.HttpSession;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/contact")
public class ContactController {

    private final ContactRepository contactRepository;

    public ContactController(ContactRepository contactRepository) {
        this.contactRepository = contactRepository;
    }

    public record ContactRequest(String name, String phone) {}

    public record ContactResponse(Long id, String name, String phone) {}


    // ADD CONTACT FOR THE AUTHENTICATED USER

    @PostMapping("/add")
    public ResponseEntity<?> addContact(
            @RequestBody ContactRequest request,
            HttpSession session) {

        Object userIdObject = session.getAttribute("AUTH_USER_ID");

        if (!(userIdObject instanceof Long userId)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("message", "Please login first."));
        }

        if (request.name() == null || request.phone() == null) {
            return ResponseEntity.badRequest()
                    .body(Map.of("message", "Name and phone are required."));
        }

        String name = request.name().trim();
        String phone = request.phone().trim();

        if (name.isEmpty() || name.length() > 100) {
            return ResponseEntity.badRequest()
                    .body(Map.of("message", "Enter a valid contact name."));
        }

        if (!phone.matches("^\\+?[0-9]{10,15}$")) {
            return ResponseEntity.badRequest()
                    .body(Map.of("message", "Enter a valid phone number."));
        }

        Contact contact = new Contact();

        contact.setUserId(userId);
        contact.setName(name);
        contact.setPhone(phone);

        Contact savedContact = contactRepository.save(contact);

        ContactResponse response = new ContactResponse(
                savedContact.getId(),
                savedContact.getName(),
                savedContact.getPhone()
        );

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }


    // GET ONLY THE AUTHENTICATED USER'S CONTACTS

    @GetMapping("/all")
    public ResponseEntity<?> getAllContacts(HttpSession session) {

        Object userIdObject = session.getAttribute("AUTH_USER_ID");

        if (!(userIdObject instanceof Long userId)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("message", "Please login first."));
        }

        List<ContactResponse> contacts =
                contactRepository.findByUserId(userId)
                        .stream()
                        .map(contact -> new ContactResponse(
                                contact.getId(),
                                contact.getName(),
                                contact.getPhone()
                        ))
                        .toList();

        return ResponseEntity.ok(contacts);
    }

}