package com.library.controller;

import com.library.model.Patron;
import com.library.model.MembershipStatus;
import com.library.service.PatronService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

/**
 * REST Controller for Patron Management operations.
 * Provides endpoints for patron registration, updates, and search.
 */
@Slf4j
@RestController
@RequestMapping("/api/patrons")
public class PatronController {
    
    private final PatronService patronService;
    
    public PatronController(PatronService patronService) {
        this.patronService = patronService;
    }
    
    @PostMapping
    public ResponseEntity<Patron> addPatron(
            @RequestParam String firstName,
            @RequestParam String lastName,
            @RequestParam String email,
            @RequestParam String phone,
            @RequestParam String address) {
        log.info("POST /api/patrons - Adding new patron: {} {}", firstName, lastName);
        Patron patron = patronService.addPatron(firstName, lastName, email, phone, address);
        return ResponseEntity.status(HttpStatus.CREATED).body(patron);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Patron> getPatron(@PathVariable Long id) {
        log.info("GET /api/patrons/{} - Getting patron", id);
        Patron patron = patronService.getPatronById(id);
        return ResponseEntity.ok(patron);
    }
    
    @GetMapping
    public ResponseEntity<List<Patron>> getAllPatrons() {
        log.info("GET /api/patrons - Getting all patrons");
        List<Patron> patrons = patronService.getAllPatrons();
        return ResponseEntity.ok(patrons);
    }
    
    @GetMapping("/email/{email}")
    public ResponseEntity<Patron> getPatronByEmail(@PathVariable String email) {
        log.info("GET /api/patrons/email/{} - Getting patron by email", email);
        Patron patron = patronService.getPatronByEmail(email);
        return ResponseEntity.ok(patron);
    }
    
    @GetMapping("/memberId/{memberId}")
    public ResponseEntity<Patron> getPatronByMemberId(@PathVariable String memberId) {
        log.info("GET /api/patrons/memberId/{} - Getting patron by member ID", memberId);
        Patron patron = patronService.getPatronByMemberId(memberId);
        return ResponseEntity.ok(patron);
    }
    
    @GetMapping("/search/firstName")
    public ResponseEntity<List<Patron>> searchByFirstName(@RequestParam String firstName) {
        log.info("GET /api/patrons/search/firstName - Searching by first name: {}", firstName);
        List<Patron> patrons = patronService.searchByFirstName(firstName);
        return ResponseEntity.ok(patrons);
    }
    
    @GetMapping("/search/lastName")
    public ResponseEntity<List<Patron>> searchByLastName(@RequestParam String lastName) {
        log.info("GET /api/patrons/search/lastName - Searching by last name: {}", lastName);
        List<Patron> patrons = patronService.searchByLastName(lastName);
        return ResponseEntity.ok(patrons);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Patron> updatePatron(
            @PathVariable Long id,
            @RequestParam String firstName,
            @RequestParam String lastName,
            @RequestParam String phone,
            @RequestParam String address) {
        log.info("PUT /api/patrons/{} - Updating patron", id);
        Patron patron = patronService.updatePatron(id, firstName, lastName, phone, address);
        return ResponseEntity.ok(patron);
    }
    
    @PutMapping("/{id}/membership-status")
    public ResponseEntity<Patron> updateMembershipStatus(
            @PathVariable Long id,
            @RequestParam MembershipStatus status) {
        log.info("PUT /api/patrons/{}/membership-status - Updating membership status to {}", id, status);
        Patron patron = patronService.updateMembershipStatus(id, status);
        return ResponseEntity.ok(patron);
    }
    
    @PostMapping("/{id}/preferences/genre")
    public ResponseEntity<Patron> addPreferredGenre(
            @PathVariable Long id,
            @RequestParam String genre) {
        log.info("POST /api/patrons/{}/preferences/genre - Adding preferred genre: {}", id, genre);
        Patron patron = patronService.addPreferredGenre(id, genre);
        return ResponseEntity.ok(patron);
    }
}
