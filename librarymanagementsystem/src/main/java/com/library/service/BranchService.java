package com.library.service;

import com.library.model.LibraryBranch;
import com.library.repository.LibraryBranchRepository;
import com.library.exception.LibraryBranchNotFoundException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

/**
 * Service class for Library Branch Management operations.
 * Supports the Multi-branch Support feature.
 */
@Slf4j
@Service
@Transactional
public class BranchService {
    
    private final LibraryBranchRepository branchRepository;
    
    public BranchService(LibraryBranchRepository branchRepository) {
        this.branchRepository = branchRepository;
    }
    
    /**
     * Create a new library branch.
     */
    public LibraryBranch createBranch(String branchName, String address, String phone, 
                                     String email, String city, String state, String zipCode) {
        log.info("Creating new library branch: {}", branchName);
        
        LibraryBranch branch = LibraryBranch.builder()
            .branchName(branchName)
            .address(address)
            .phone(phone)
            .email(email)
            .city(city)
            .state(state)
            .zipCode(zipCode)
            .build();
        
        return branchRepository.save(branch);
    }
    
    /**
     * Get branch by ID.
     */
    public LibraryBranch getBranchById(Long branchId) {
        log.debug("Getting branch with id: {}", branchId);
        return branchRepository.findById(branchId)
            .orElseThrow(() -> LibraryBranchNotFoundException.withId(branchId));
    }
    
    /**
     * Get branch by name.
     */
    public LibraryBranch getBranchByName(String branchName) {
        log.debug("Getting branch with name: {}", branchName);
        return branchRepository.findByBranchName(branchName)
            .orElseThrow(() -> new LibraryBranchNotFoundException("Branch not found with name: " + branchName));
    }
    
    /**
     * Get all branches.
     */
    public List<LibraryBranch> getAllBranches() {
        log.debug("Getting all library branches");
        return branchRepository.findAll();
    }
    
    /**
     * Get branches by city.
     */
    public List<LibraryBranch> getBranchesByCity(String city) {
        log.debug("Getting branches in city: {}", city);
        return branchRepository.findByCity(city);
    }
    
    /**
     * Get branches by state.
     */
    public List<LibraryBranch> getBranchesByState(String state) {
        log.debug("Getting branches in state: {}", state);
        return branchRepository.findByState(state);
    }
    
    /**
     * Update branch information.
     */
    public LibraryBranch updateBranch(Long branchId, String address, String phone, 
                                     String email, String city, String state, String zipCode) {
        log.info("Updating branch with id: {}", branchId);
        
        LibraryBranch branch = getBranchById(branchId);
        
        branch.setAddress(address);
        branch.setPhone(phone);
        branch.setEmail(email);
        branch.setCity(city);
        branch.setState(state);
        branch.setZipCode(zipCode);
        
        return branchRepository.save(branch);
    }
    
    /**
     * Delete a branch.
     */
    public void deleteBranch(Long branchId) {
        log.info("Deleting branch with id: {}", branchId);
        branchRepository.deleteById(branchId);
    }
}
