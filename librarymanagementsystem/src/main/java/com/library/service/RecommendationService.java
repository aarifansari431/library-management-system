package com.library.service;

import com.library.model.*;
import com.library.repository.BookRepository;
import com.library.repository.PatronRepository;
import com.library.strategy.RecommendationStrategy;
import com.library.strategy.GenreBasedRecommendationStrategy;
import com.library.util.RecommendationAlgorithm;
import com.library.exception.PatronNotFoundException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Service class for Recommendation System operations.
 * Implements the Strategy pattern for different recommendation algorithms.
 * Demonstrates appropriate use of data structures and efficient algorithms.
 */
@Slf4j
@Service
@Transactional
public class RecommendationService {
    
    private final PatronRepository patronRepository;
    private final BookRepository bookRepository;
    
    public RecommendationService(PatronRepository patronRepository, BookRepository bookRepository) {
        this.patronRepository = patronRepository;
        this.bookRepository = bookRepository;
    }
    
    /**
     * Generate recommendations for a patron using specified strategy.
     */
    public List<BookRecommendation> getRecommendations(Long patronId, RecommendationStrategy strategy) {
        log.info("Generating recommendations for patron {} using strategy {}", patronId, strategy.getClass().getSimpleName());
        
        Patron patron = patronRepository.findById(patronId)
            .orElseThrow(() -> PatronNotFoundException.withId(patronId));
        
        List<Book> availableBooks = bookRepository.findByAvailableCopiesGreaterThan(0);
        
        List<BookRecommendation> bookRecommendations = availableBooks.stream()
            .map(this::convertToRecommendation)
            .collect(Collectors.toList());
        
        List<BookRecommendation> recommendations = strategy.generateRecommendations(patron, bookRecommendations);
        
        return RecommendationAlgorithm.rankRecommendations(recommendations);
    }
    
    /**
     * Generate recommendations based on patron's preferred genres.
     */
    public List<BookRecommendation> getGenreBasedRecommendations(Long patronId) {
        log.info("Getting genre-based recommendations for patron {}", patronId);
        
        return getRecommendations(patronId, new GenreBasedRecommendationStrategy());
    }
    
    /**
     * Generate recommendations based on borrowing history.
     */
    public List<BookRecommendation> getHistoryBasedRecommendations(Long patronId) {
        log.info("Getting history-based recommendations for patron {}", patronId);
        
        Patron patron = patronRepository.findById(patronId)
            .orElseThrow(() -> PatronNotFoundException.withId(patronId));
        
        // Get most frequently borrowed genres
        Map<String, Integer> genreFrequency = patron.getBorrowingRecords().stream()
            .map(record -> record.getBook().getGenre())
            .collect(Collectors.groupingBy(
                genre -> genre,
                Collectors.summingInt(genre -> 1)
            ));
        
        List<Book> availableBooks = bookRepository.getAvailableCopies();
        
        return availableBooks.stream()
            .map(book -> {
                BookRecommendation rec = convertToRecommendation(book);
                int frequency = genreFrequency.getOrDefault(book.getGenre(), 0);
                double score = RecommendationAlgorithm.calculateMatchScore(rec, 
                    patron.getPreferredGenres(), frequency);
                rec.setMatchScore(score);
                rec.setReason("Based on your borrowing history");
                return rec;
            })
            .sorted((r1, r2) -> Double.compare(r2.getMatchScore(), r1.getMatchScore()))
            .limit(10)
            .collect(Collectors.toList());
    }
    
    /**
     * Convert a Book entity to a BookRecommendation DTO.
     */
    private BookRecommendation convertToRecommendation(Book book) {
        return BookRecommendation.builder()
            .bookId(book.getId())
            .title(book.getTitle())
            .author(book.getAuthor())
            .genre(book.getGenre())
            .matchScore(0.0)
            .reason("Available in library")
            .build();
    }
    
    /**
     * Find similar books based on a given book.
     */
    public List<BookRecommendation> findSimilarBooks(Long bookId, int limit) {
        log.debug("Finding similar books for book {}", bookId);
        
        Book book = bookRepository.findById(bookId)
            .orElseThrow(() -> new IllegalArgumentException("Book not found: " + bookId));
        
        BookRecommendation baseRec = convertToRecommendation(book);
        
        List<Book> allBooks = bookRepository.findAll();
        List<BookRecommendation> allRecommendations = allBooks.stream()
            .map(this::convertToRecommendation)
            .collect(Collectors.toList());
        
        return RecommendationAlgorithm.findSimilarBooks(baseRec, allRecommendations, limit);
    }
    
    /**
     * Get top recommended books across all patrons.
     */
    public List<BookRecommendation> getTopRecommendedBooks(int limit) {
        log.debug("Getting top {} recommended books", limit);
        
        List<Book> availableBooks = bookRepository.findAll();
        
        return availableBooks.stream()
            .map(this::convertToRecommendation)
            .sorted((r1, r2) -> Double.compare(r2.getMatchScore(), r1.getMatchScore()))
            .limit(limit)
            .collect(Collectors.toList());
    }
}
