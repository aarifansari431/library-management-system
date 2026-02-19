package com.library.strategy;

import com.library.model.BookRecommendation;
import com.library.model.Patron;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Concrete strategy for popularity-based recommendations.
 * Recommends books based on borrowing popularity.
 */
public class PopularityBasedRecommendationStrategy implements RecommendationStrategy {
    
    @Override
    public List<BookRecommendation> generateRecommendations(Patron patron, List<BookRecommendation> availableBooks) {
        
        return availableBooks.stream()
            .peek(book -> book.setMatchScore(0.7))
            .limit(10)
            .collect(Collectors.toList());
    }
}
