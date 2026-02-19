package com.library.controller;

import com.library.model.BorrowingRecord;
import com.library.service.LendingService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

/**
 * REST Controller for Lending Process operations.
 * Provides endpoints for checkout, return, and loan management.
 */
@RestController
@RequestMapping("/api/lending")
public class LendingController {
    
    private final LendingService lendingService;
    
    public LendingController(LendingService lendingService) {
        this.lendingService = lendingService;
    }
    
    @PostMapping("/checkout")
    public ResponseEntity<BorrowingRecord> checkoutBook(
            @RequestParam Long patronId,
            @RequestParam Long bookId) {
        BorrowingRecord record = lendingService.checkoutBook(patronId, bookId);
        return ResponseEntity.status(HttpStatus.CREATED).body(record);
    }
    
    @PostMapping("/{recordId}/return")
    public ResponseEntity<BorrowingRecord> returnBook(@PathVariable Long recordId) {
        BorrowingRecord record = lendingService.returnBook(recordId);
        return ResponseEntity.ok(record);
    }
    
    @GetMapping("/patron/{patronId}/history")
    public ResponseEntity<List<BorrowingRecord>> getPatronBorrowingHistory(@PathVariable Long patronId) {
        List<BorrowingRecord> records = lendingService.getPatronBorrowingHistory(patronId);
        return ResponseEntity.ok(records);
    }
    
    @GetMapping("/patron/{patronId}/active")
    public ResponseEntity<List<BorrowingRecord>> getActiveLoans(@PathVariable Long patronId) {
        List<BorrowingRecord> records = lendingService.getActiveLoans(patronId);
        return ResponseEntity.ok(records);
    }
    
    @GetMapping("/overdue")
    public ResponseEntity<List<BorrowingRecord>> getOverdueRecords() {
        List<BorrowingRecord> records = lendingService.getOverdueRecords();
        return ResponseEntity.ok(records);
    }
    
    @GetMapping("/book/{bookId}/history")
    public ResponseEntity<List<BorrowingRecord>> getBookBorrowingHistory(@PathVariable Long bookId) {
        List<BorrowingRecord> records = lendingService.getBookBorrowingHistory(bookId);
        return ResponseEntity.ok(records);
    }
    
    @PostMapping("/{recordId}/renew")
    public ResponseEntity<BorrowingRecord> renewLoan(@PathVariable Long recordId) {
        BorrowingRecord record = lendingService.renewLoan(recordId);
        return ResponseEntity.ok(record);
    }
}
