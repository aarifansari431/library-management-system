package com.library.service;

import com.library.model.Patron;
import com.library.model.MembershipStatus;
import com.library.repository.PatronRepository;
import com.library.exception.PatronNotFoundException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.UUID;

/**
 * Service class for Patron Management operations.
 * Implements SOLID principles and encapsulation.
 */
@Slf4j
@Service
@Transactional
public class PatronService {
    
    private final PatronRepository patronRepository;
    
    public PatronService(PatronRepository patronRepository) {
        this.patronRepository = patronRepository;
    }
    
    /**
     * Add a new patron to the library system.
     */
    public Patron addPatron(String firstName, String lastName, String email, 
                           String phone, String address) {
        log.info("Adding new patron: {} {}", firstName, lastName);
        
        String memberId = generateMemberId();
        
        Patron patron = Patron.builder()
            .firstName(firstName)
            .lastName(lastName)
            .email(email)
            .phone(phone)
            .address(address)
            .memberId(memberId)
            .membershipStatus(MembershipStatus.ACTIVE)
            .build();
        
        return patronRepository.save(patron);
    }
    
    /**
     * Update patron information.
     */
    public Patron updatePatron(Long patronId, String firstName, String lastName, 
                              String phone, String address) {
        log.info("Updating patron with id: {}", patronId);
        
        Patron patron = patronRepository.findById(patronId)
            .orElseThrow(() -> PatronNotFoundException.withId(patronId));
        
        patron.setFirstName(firstName);
        patron.setLastName(lastName);
        patron.setPhone(phone);
        patron.setAddress(address);
        
        return patronRepository.save(patron);
    }
    
    /**
     * Get patron by ID.
     */
    public Patron getPatronById(Long patronId) {
        log.debug("Getting patron with id: {}", patronId);
        return patronRepository.findById(patronId)
            .orElseThrow(() -> PatronNotFoundException.withId(patronId));
    }
    
    /**
     * Get patron by email.
     */
    public Patron getPatronByEmail(String email) {
        log.debug("Getting patron with email: {}", email);
        return patronRepository.findByEmail(email)
            .orElseThrow(() -> PatronNotFoundException.withEmail(email));
    }
    
    /**
     * Get patron by member ID.
     */
    public Patron getPatronByMemberId(String memberId) {
        log.debug("Getting patron with member id: {}", memberId);
        return patronRepository.findByMemberId(memberId)
            .orElseThrow(() -> new PatronNotFoundException("Patron not found with member id: " + memberId));
    }
    
    /**
     * Search patrons by first name.
     */
    public List<Patron> searchByFirstName(String firstName) {
        log.debug("Searching patrons by first name: {}", firstName);
        return patronRepository.findByFirstNameContainingIgnoreCase(firstName);
    }
    
    /**
     * Search patrons by last name.
     */
    public List<Patron> searchByLastName(String lastName) {
        log.debug("Searching patrons by last name: {}", lastName);
        return patronRepository.findByLastNameContainingIgnoreCase(lastName);
    }
    
    /**
     * Get all patrons.
     */
    public List<Patron> getAllPatrons() {
        log.debug("Getting all patrons");
        return patronRepository.findAll();
    }
    
    /**
     * Update patron membership status.
     */
    public Patron updateMembershipStatus(Long patronId, MembershipStatus status) {
        log.info("Updating membership status for patron {}: {}", patronId, status);
        
        Patron patron = getPatronById(patronId);
        patron.setMembershipStatus(status);
        
        return patronRepository.save(patron);
    }
    
    /**
     * Add a preferred genre for recommendations.
     */
    public Patron addPreferredGenre(Long patronId, String genre) {
        log.info("Adding preferred genre for patron {}: {}", patronId, genre);
        
        Patron patron = getPatronById(patronId);
        patron.addPreferredGenre(genre);
        
        return patronRepository.save(patron);
    }
    
    /**
     * Generate a unique member ID.
     */
    private String generateMemberId() {
        return "MEM-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }
}
