package com.library.model;

import lombok.*;

/**
 * Recommendation entity representing a book recommendation for a patron.
 * Part of the Recommendation System feature.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BookRecommendation {
    
    private Long bookId;
    private String title;
    private String author;
    private String genre;
    private Double matchScore;
    private String reason;
    
    /**
     * Compare recommendations by score in descending order.
     */
    public static int compareByScore(BookRecommendation r1, BookRecommendation r2) {
        return Double.compare(r2.getMatchScore(), r1.getMatchScore());
    }
}
