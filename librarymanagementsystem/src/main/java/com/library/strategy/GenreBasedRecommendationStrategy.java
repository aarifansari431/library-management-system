package com.library.strategy;

import com.library.model.BookRecommendation;
import com.library.model.Patron;
import lombok.extern.slf4j.Slf4j;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Concrete strategy for genre-based recommendations.
 * Recommends books based on patron's preferred genres.
 */
@Slf4j
public class GenreBasedRecommendationStrategy implements RecommendationStrategy {
    
    @Override
    public List<BookRecommendation> generateRecommendations(Patron patron, List<BookRecommendation> availableBooks) {
        log.debug("Generating genre-based recommendations for patron: {}", patron.getId());
        
        if (patron.getPreferredGenres().isEmpty()) {
            log.warn("Patron {} has no preferred genres", patron.getId());
            return availableBooks.stream()
                .limit(5)
                .collect(Collectors.toList());
        }
        
        return availableBooks.stream()
            .filter(book -> patron.getPreferredGenres().contains(book.getGenre()))
            .peek(book -> book.setMatchScore(0.8))
            .limit(5)
            .collect(Collectors.toList());
    }
}
