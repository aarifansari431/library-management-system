package com.library.controller;

import com.library.model.BorrowingRecord;
import com.library.service.LendingService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

/**
 * REST Controller for Lending Process operations.
 * Provides endpoints for checkout, return, and loan management.
 */
@Slf4j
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
        log.info("POST /api/lending/checkout - Patron {} checking out book {}", patronId, bookId);
        BorrowingRecord record = lendingService.checkoutBook(patronId, bookId);
        return ResponseEntity.status(HttpStatus.CREATED).body(record);
    }
    
    @PostMapping("/{recordId}/return")
    public ResponseEntity<BorrowingRecord> returnBook(@PathVariable Long recordId) {
        log.info("POST /api/lending/{}/return - Returning book", recordId);
        BorrowingRecord record = lendingService.returnBook(recordId);
        return ResponseEntity.ok(record);
    }
    
    @GetMapping("/patron/{patronId}/history")
    public ResponseEntity<List<BorrowingRecord>> getPatronBorrowingHistory(@PathVariable Long patronId) {
        log.info("GET /api/lending/patron/{}/history - Getting borrowing history", patronId);
        List<BorrowingRecord> records = lendingService.getPatronBorrowingHistory(patronId);
        return ResponseEntity.ok(records);
    }
    
    @GetMapping("/patron/{patronId}/active")
    public ResponseEntity<List<BorrowingRecord>> getActiveLoans(@PathVariable Long patronId) {
        log.info("GET /api/lending/patron/{}/active - Getting active loans", patronId);
        List<BorrowingRecord> records = lendingService.getActiveLoans(patronId);
        return ResponseEntity.ok(records);
    }
    
    @GetMapping("/overdue")
    public ResponseEntity<List<BorrowingRecord>> getOverdueRecords() {
        log.info("GET /api/lending/overdue - Getting overdue records");
        List<BorrowingRecord> records = lendingService.getOverdueRecords();
        return ResponseEntity.ok(records);
    }
    
    @GetMapping("/book/{bookId}/history")
    public ResponseEntity<List<BorrowingRecord>> getBookBorrowingHistory(@PathVariable Long bookId) {
        log.info("GET /api/lending/book/{}/history - Getting borrowing history for book", bookId);
        List<BorrowingRecord> records = lendingService.getBookBorrowingHistory(bookId);
        return ResponseEntity.ok(records);
    }
    
    @PostMapping("/{recordId}/renew")
    public ResponseEntity<BorrowingRecord> renewLoan(@PathVariable Long recordId) {
        log.info("POST /api/lending/{}/renew - Renewing loan", recordId);
        BorrowingRecord record = lendingService.renewLoan(recordId);
        return ResponseEntity.ok(record);
    }
}
