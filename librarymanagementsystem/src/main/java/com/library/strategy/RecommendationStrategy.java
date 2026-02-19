package com.library.strategy;

import com.library.model.BookRecommendation;
import com.library.model.Patron;
import java.util.List;

/**
 * Strategy interface for different recommendation algorithms.
 * Implements the Strategy design pattern to support multiple recommendation strategies.
 */
public interface RecommendationStrategy {
    
    /**
     * Generate recommendations for a patron based on strategy.
     */
    List<BookRecommendation> generateRecommendations(Patron patron, List<BookRecommendation> availableBooks);
}
