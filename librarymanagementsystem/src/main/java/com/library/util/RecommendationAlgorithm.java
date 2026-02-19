package com.library.util;

import com.library.model.BookRecommendation;
import lombok.extern.slf4j.Slf4j;
import java.util.*;

/**
 * Utility class containing recommendation algorithms.
 * Uses appropriate data structures for efficient recommendation generation.
 */
@Slf4j
public class RecommendationAlgorithm {
    
    /**
     * Calculate recommendation score based on multiple factors.
     * Uses a weighted averaging algorithm.
     */
    public static double calculateMatchScore(BookRecommendation book, 
                                            Set<String> patronGenres, 
                                            int borrowCount) {
        double score = 0.0;
        
        // Genre match weight: 50%
        if (patronGenres.contains(book.getGenre())) {
            score += 0.5;
        }
        
        // Popularity weight: 30%
        double popularityScore = Math.min(borrowCount / 100.0, 0.3);
        score += popularityScore;
        
        // Base score: 20%
        score += 0.2;
        
        return Math.round(score * 100.0) / 100.0;
    }
    
    /**
     * Find similar books based on genre.
     * Uses a Set for efficient lookup and storage.
     */
    public static List<BookRecommendation> findSimilarBooks(BookRecommendation baseBook, 
                                                            List<BookRecommendation> allBooks,
                                                            int limit) {
        log.debug("Finding similar books for: {}", baseBook.getTitle());
        
        return allBooks.stream()
            .filter(book -> book.getGenre().equals(baseBook.getGenre()))
            .filter(book -> !book.getId().equals(baseBook.getId()))
            .sorted((b1, b2) -> Double.compare(b2.getMatchScore(), b1.getMatchScore()))
            .limit(limit)
            .toList();
    }
    
    /**
     * Rank recommendations using a priority queue for efficiency.
     */
    public static List<BookRecommendation> rankRecommendations(List<BookRecommendation> recommendations) {
        PriorityQueue<BookRecommendation> rankingQueue = 
            new PriorityQueue<>((b1, b2) -> Double.compare(b2.getMatchScore(), b1.getMatchScore()));
        
        rankingQueue.addAll(recommendations);
        
        List<BookRecommendation> rankedList = new ArrayList<>();
        while (!rankingQueue.isEmpty()) {
            rankedList.add(rankingQueue.poll());
        }
        
        return rankedList;
    }
}
