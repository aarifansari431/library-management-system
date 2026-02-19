package com.library.service;

import com.library.model.*;
import com.library.repository.BorrowingRecordRepository;
import com.library.repository.BookRepository;
import com.library.repository.PatronRepository;
import com.library.exception.BookNotFoundException;
import com.library.exception.BookNotAvailableException;
import com.library.exception.PatronNotFoundException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.List;

/**
 * Service class for Lending Process operations.
 * Handles book checkout and return functionality.
 * Implements SOLID principles and business logic encapsulation.
 */
@Slf4j
@Service
@Transactional
public class LendingService {
    
    private final BorrowingRecordRepository borrowingRecordRepository;
    private final BookRepository bookRepository;
    private final PatronRepository patronRepository;
    
    private static final int LENDING_DURATION_DAYS = 14;
    
    public LendingService(BorrowingRecordRepository borrowingRecordRepository,
                         BookRepository bookRepository,
                         PatronRepository patronRepository) {
        this.borrowingRecordRepository = borrowingRecordRepository;
        this.bookRepository = bookRepository;
        this.patronRepository = patronRepository;
    }
    
    /**
     * Checkout a book for a patron.
     */
    public BorrowingRecord checkoutBook(Long patronId, Long bookId) {
        log.info("Checking out book {} for patron {}", bookId, patronId);
        
        Patron patron = patronRepository.findById(patronId)
            .orElseThrow(() -> PatronNotFoundException.withId(patronId));
        
        Book book = bookRepository.findById(bookId)
            .orElseThrow(() -> BookNotFoundException.withId(bookId));
        
        if (!book.borrowCopy()) {
            log.warn("Book {} is not available for borrowing", bookId);
            throw new BookNotAvailableException("Book is not available for borrowing");
        }
        
        LocalDateTime borrowingDate = LocalDateTime.now();
        LocalDateTime dueDate = borrowingDate.plus(LENDING_DURATION_DAYS, ChronoUnit.DAYS);
        
        BorrowingRecord record = BorrowingRecord.builder()
            .patron(patron)
            .book(book)
            .borrowingDate(borrowingDate)
            .dueDate(dueDate)
            .status(BorrowingStatus.ACTIVE)
            .build();
        
        bookRepository.save(book);
        return borrowingRecordRepository.save(record);
    }
    
    /**
     * Return a book.
     */
    public BorrowingRecord returnBook(Long recordId) {
        log.info("Returning borrowing record {}", recordId);
        
        BorrowingRecord record = borrowingRecordRepository.findById(recordId)
            .orElseThrow(() -> new IllegalArgumentException("Borrowing record not found: " + recordId));
        
        record.returnBook();
        record.getBook().returnCopy();
        
        bookRepository.save(record.getBook());
        return borrowingRecordRepository.save(record);
    }
    
    /**
     * Get all borrowing records for a patron.
     */
    public List<BorrowingRecord> getPatronBorrowingHistory(Long patronId) {
        log.debug("Getting borrowing history for patron {}", patronId);
        return borrowingRecordRepository.findByPatronId(patronId);
    }
    
    /**
     * Get active borrowing records for a patron.
     */
    public List<BorrowingRecord> getActiveLoans(Long patronId) {
        log.debug("Getting active loans for patron {}", patronId);
        return borrowingRecordRepository.findActiveBorrowingsByPatronId(patronId);
    }
    
    /**
     * Get overdue borrowing records.
     */
    public List<BorrowingRecord> getOverdueRecords() {
        log.debug("Getting overdue records");
        
        List<BorrowingRecord> records = borrowingRecordRepository.findOverdueRecords();
        
        records.forEach(record -> {
            if (record.isOverdue() && record.getStatus() != BorrowingStatus.OVERDUE) {
                record.setStatus(BorrowingStatus.OVERDUE);
                borrowingRecordRepository.save(record);
            }
        });
        
        return records;
    }
    
    /**
     * Get borrowing records for a specific book.
     */
    public List<BorrowingRecord> getBookBorrowingHistory(Long bookId) {
        log.debug("Getting borrowing history for book {}", bookId);
        return borrowingRecordRepository.findByBookId(bookId);
    }
    
    /**
     * Renew a loan by extending the due date.
     */
    public BorrowingRecord renewLoan(Long recordId) {
        log.info("Renewing loan for borrowing record {}", recordId);
        
        BorrowingRecord record = borrowingRecordRepository.findById(recordId)
            .orElseThrow(() -> new IllegalArgumentException("Borrowing record not found: " + recordId));
        
        if (record.getStatus() == BorrowingStatus.RETURNED) {
            throw new IllegalStateException("Cannot renew a returned book");
        }
        
        LocalDateTime newDueDate = record.getDueDate().plus(LENDING_DURATION_DAYS, ChronoUnit.DAYS);
        record.setDueDate(newDueDate);
        
        return borrowingRecordRepository.save(record);
    }
}
