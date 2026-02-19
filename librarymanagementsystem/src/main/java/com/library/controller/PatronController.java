package com.library.controller;

import com.library.model.Patron;
import com.library.model.MembershipStatus;
import com.library.service.PatronService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

/**
 * REST Controller for Patron Management operations.
 * Provides endpoints for patron registration, updates, and search.
 */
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
        Patron patron = patronService.addPatron(firstName, lastName, email, phone, address);
        return ResponseEntity.status(HttpStatus.CREATED).body(patron);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Patron> getPatron(@PathVariable Long id) {
        Patron patron = patronService.getPatronById(id);
        return ResponseEntity.ok(patron);
    }
    
    @GetMapping
    public ResponseEntity<List<Patron>> getAllPatrons() {
        List<Patron> patrons = patronService.getAllPatrons();
        return ResponseEntity.ok(patrons);
    }
    
    @GetMapping("/email/{email}")
    public ResponseEntity<Patron> getPatronByEmail(@PathVariable String email) {
        Patron patron = patronService.getPatronByEmail(email);
        return ResponseEntity.ok(patron);
    }
    
    @GetMapping("/memberId/{memberId}")
    public ResponseEntity<Patron> getPatronByMemberId(@PathVariable String memberId) {
        Patron patron = patronService.getPatronByMemberId(memberId);
        return ResponseEntity.ok(patron);
    }
    
    @GetMapping("/search/firstName")
    public ResponseEntity<List<Patron>> searchByFirstName(@RequestParam String firstName) {
        List<Patron> patrons = patronService.searchByFirstName(firstName);
        return ResponseEntity.ok(patrons);
    }
    
    @GetMapping("/search/lastName")
    public ResponseEntity<List<Patron>> searchByLastName(@RequestParam String lastName) {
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
        Patron patron = patronService.updatePatron(id, firstName, lastName, phone, address);
        return ResponseEntity.ok(patron);
    }
    
    @PutMapping("/{id}/membership-status")
    public ResponseEntity<Patron> updateMembershipStatus(
            @PathVariable Long id,
            @RequestParam MembershipStatus status) {
        Patron patron = patronService.updateMembershipStatus(id, status);
        return ResponseEntity.ok(patron);
    }
    
    @PostMapping("/{id}/preferences/genre")
    public ResponseEntity<Patron> addPreferredGenre(
            @PathVariable Long id,
            @RequestParam String genre) {
        Patron patron = patronService.addPreferredGenre(id, genre);
        return ResponseEntity.ok(patron);
    }
}
