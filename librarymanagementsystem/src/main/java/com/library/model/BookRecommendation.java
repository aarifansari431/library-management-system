package com.library.model;

public class BookRecommendation {
    
    private Long bookId;
    private String title;
    private String author;
    private String genre;
    private Double matchScore;
    private String reason;
    
    public BookRecommendation() {}
    
    public BookRecommendation(Long bookId, String title, String author, String genre, Double matchScore, String reason) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.genre = genre;
        this.matchScore = matchScore;
        this.reason = reason;
    }
    
    public static int compareByScore(BookRecommendation r1, BookRecommendation r2) {
        return Double.compare(r2.getMatchScore(), r1.getMatchScore());
    }
    
    public Long getBookId() { return bookId; }
    public void setBookId(Long bookId) { this.bookId = bookId; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }
    public String getGenre() { return genre; }
    public void setGenre(String genre) { this.genre = genre; }
    public Double getMatchScore() { return matchScore; }
    public void setMatchScore(Double matchScore) { this.matchScore = matchScore; }
    public String getReason() { return reason; }
    public void setReason(String reason) { this.reason = reason; }

    @Override
    public String toString() {
        return "BookRecommendation{bookId=" + bookId + ", title='" + title + '\'' + 
               ", genre='" + genre + '\'' + ", matchScore=" + matchScore + '}';
    }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private Long bookId;
        private String title, author, genre, reason;
        private Double matchScore;
        
        public Builder bookId(Long bookId) { this.bookId = bookId; return this; }
        public Builder title(String title) { this.title = title; return this; }
        public Builder author(String author) { this.author = author; return this; }
        public Builder genre(String genre) { this.genre = genre; return this; }
        public Builder matchScore(Double matchScore) { this.matchScore = matchScore; return this; }
        public Builder reason(String reason) { this.reason = reason; return this; }
        
        public BookRecommendation build() {
            BookRecommendation rec = new BookRecommendation();
            rec.bookId = this.bookId;
            rec.title = this.title;
            rec.author = this.author;
            rec.genre = this.genre;
            rec.matchScore = this.matchScore;
            rec.reason = this.reason;
            return rec;
        }
    }
}
