# Library Management System

A comprehensive, enterprise-grade Library Management System built with **Java**, **Spring Boot**, and **Maven**. This system demonstrates advanced Object-Oriented Programming (OOP) principles, SOLID design patterns, and professional software engineering practices.

## 📋 Overview

The Library Management System helps librarians efficiently manage books, patrons, and lending processes across multiple library branches. It features a modern microservice-ready architecture with comprehensive business logic and data persistence using Spring Data JPA.

### Key Features 

- **📚 Book Management**: Add, remove, update, and search books in the library inventory
- **👥 Patron Management**: Register patrons, track membership status, and maintain borrowing history
- **🔄 Lending Process**: Handle book checkouts, returns, and loan renewals
- **📦 Inventory Management**: Track available and borrowed books across branches
- **🌳 Multi-branch Support**: Manage multiple library branches with inter-branch book transfers
- **📅 Reservation System**: Allow patrons to reserve books with queue management and notifications
- **🎯 Recommendation System**: Intelligent book recommendations based on borrowing history and preferences
- **🔔 Notification System**: Automatic notifications for reservation status changes

## 🏗️ Architecture & Design Patterns

### Object-Oriented Programming (OOP)

The system leverages all four pillars of OOP:

1. **Encapsulation**: Each entity encapsulates its state and behavior
   - Book, Patron, BorrowingRecord, Reservation classes manage their own data

2. **Abstraction**: Abstract concepts are represented through interfaces and abstract classes
   - ReservationObserver interface for notification system
   - RecommendationStrategy interface for different algorithms

3. **Inheritance**: Strategic use of inheritance for code reuse
   - Custom exceptions extending RuntimeException

4. **Polymorphism**: Utilizing polymorphic behavior
   - Multiple strategy implementations (GenreBasedRecommendationStrategy, PopularityBasedRecommendationStrategy)
   - Observer pattern implementations

### SOLID Principles

1. **Single Responsibility Principle (SRP)**
   - Each service handles one aspect of the business logic
   - BookService manages books, PatronService manages patrons, etc.

2. **Open/Closed Principle (OCP)**
   - Strategy pattern allows extending recommendation algorithms without modifying existing code
   - Observer pattern supports adding new notification types easily

3. **Liskov Substitution Principle (LSP)**
   - All RecommendationStrategy implementations are substitutable

4. **Interface Segregation Principle (ISP)**
   - Focused interfaces: ReservationObserver, RecommendationStrategy

5. **Dependency Inversion Principle (DIP)**
   - Services depend on repositories (abstractions), not on concrete implementation details
   - Spring's dependency injection manages dependencies

### Design Patterns Implemented

#### 1. **Observer Pattern** (Notification System)
Located in: `com.library.observer`

- **Purpose**: Implement a notification system that automatically notifies patrons when reserved books become available
- **Components**:
  - `ReservationObserver`: Observer interface
  - `NotificationObserver`: Concrete observer implementation
  - `ReservationSubject`: Subject that notifies observers

```java
// Usage in ReservationService
reservationSubject.notifyBookAvailable(reservation);
reservationSubject.notifyReservationExpiring(reservation);
```

#### 2. **Factory Pattern** (Book Creation)
Located in: `com.library.factory.BookFactory`

- **Purpose**: Encapsulate the creation logic of Book objects
- **Benefits**: Centralizes book creation, ensures consistent initialization

```java
Book book = BookFactory.createBook(title, author, isbn, publicationYear, genre, totalCopies, branch);
```

#### 3. **Strategy Pattern** (Recommendation System)
Located in: `com.library.strategy`

- **Purpose**: Support multiple recommendation algorithms that can be selected at runtime
- **Implementations**:
  - `GenreBasedRecommendationStrategy`: Recommends books based on genre preferences
  - `PopularityBasedRecommendationStrategy`: Recommends widely borrowed books

```java
List<BookRecommendation> recs = recommendationService.getRecommendations(patronId, new GenreBasedRecommendationStrategy());
```

## 📦 Project Structure

```
librarymanagementsystem/
├── pom.xml                          # Maven configuration with Spring Boot dependencies
└── src/
    ├── main/
    │   ├── java/com/library/
    │   │   ├── LibraryManagementSystemApplication.java     # Main entry point
    │   │   ├── model/                # Domain entities
    │   │   │   ├── Book.java
    │   │   │   ├── Patron.java
    │   │   │   ├── BorrowingRecord.java
    │   │   │   ├── Reservation.java
    │   │   │   ├── LibraryBranch.java
    │   │   │   ├── BookRecommendation.java
    │   │   │   └── (Status Enums)
    │   │   ├── service/               # Business logic layer
    │   │   │   ├── BookService.java
    │   │   │   ├── PatronService.java
    │   │   │   ├── LendingService.java
    │   │   │   ├── ReservationService.java
    │   │   │   ├── RecommendationService.java
    │   │   │   └── BranchService.java
    │   │   ├── repository/            # Data access layer
    │   │   │   ├── BookRepository.java
    │   │   │   ├── PatronRepository.java
    │   │   │   ├── BorrowingRecordRepository.java
    │   │   │   ├── ReservationRepository.java
    │   │   │   └── LibraryBranchRepository.java
    │   │   ├── controller/            # REST endpoints
    │   │   │   ├── BookController.java
    │   │   │   ├── PatronController.java
    │   │   │   ├── LendingController.java
    │   │   │   └── ReservationController.java
    │   │   ├── observer/              # Observer pattern implementation
    │   │   │   ├── ReservationObserver.java
    │   │   │   ├── NotificationObserver.java
    │   │   │   └── ReservationSubject.java
    │   │   ├── factory/               # Factory pattern implementation
    │   │   │   └── BookFactory.java
    │   │   ├── strategy/              # Strategy pattern implementation
    │   │   │   ├── RecommendationStrategy.java
    │   │   │   ├── GenreBasedRecommendationStrategy.java
    │   │   │   └── PopularityBasedRecommendationStrategy.java
    │   │   ├── util/                  # Utility classes
    │   │   │   └── RecommendationAlgorithm.java
    │   │   ├── exception/             # Custom exceptions
    │   │   │   ├── BookNotFoundException.java
    │   │   │   ├── PatronNotFoundException.java
    │   │   │   ├── BookNotAvailableException.java
    │   │   │   └── LibraryBranchNotFoundException.java
    │   │   └── config/                # Spring configuration
    │   │       └── ApplicationConfig.java
    │   └── resources/
    │       ├── application.properties
    │       └── logback.xml
    └── test/
        └── java/com/library/
            └── LibraryManagementSystemApplicationTests.java
```

## 🏛️ Class Diagram

```mermaid
graph TB
    subgraph Models["Domain Models"]
        Book["<b>Book</b><br/>- id: Long<br/>- title: String<br/>- author: String<br/>- isbn: String<br/>- availableCopies: Integer<br/>+ borrowCopy(): boolean<br/>+ returnCopy(): void"]
        
        Patron["<b>Patron</b><br/>- id: Long<br/>- firstName: String<br/>- lastName: String<br/>- email: String<br/>- memberId: String<br/>- preferredGenres: Set<String><br/>+ getFullName(): String<br/>+ addPreferredGenre(): void"]
        
        BorrowingRecord["<b>BorrowingRecord</b><br/>- id: Long<br/>- borrowingDate: LocalDateTime<br/>- dueDate: LocalDateTime<br/>- returnDate: LocalDateTime<br/>- status: BorrowingStatus<br/>+ isOverdue(): boolean<br/>+ returnBook(): void"]
        
        Reservation["<b>Reservation</b><br/>- id: Long<br/>- reservationDate: LocalDateTime<br/>- status: ReservationStatus<br/>- queuePosition: Integer<br/>+ isExpired(): boolean"]
        
        LibraryBranch["<b>LibraryBranch</b><br/>- id: Long<br/>- branchName: String<br/>- address: String<br/>- city: String<br/>+ getTotalBooks(): int<br/>+ getTotalAvailableCopies(): int"]
        
        BookRecommendation["<b>BookRecommendation</b><br/>- bookId: Long<br/>- title: String<br/>- genre: String<br/>- matchScore: Double"]
    end
    
    subgraph Services["Service Layer"]
        BookService["<b>BookService</b><br/>+ addBook(): Book<br/>+ searchByTitle(): List<Book><br/>+ searchByAuthor(): List<Book><br/>+ getAvailableBooks(): List<Book>"]
        
        PatronService["<b>PatronService</b><br/>+ addPatron(): Patron<br/>+ getPatronById(): Patron<br/>+ updateMembershipStatus(): Patron<br/>+ addPreferredGenre(): Patron"]
        
        LendingService["<b>LendingService</b><br/>+ checkoutBook(): BorrowingRecord<br/>+ returnBook(): BorrowingRecord<br/>+ renewLoan(): BorrowingRecord<br/>+ getActiveLoans(): List<BorrowingRecord>"]
        
        ReservationService["<b>ReservationService</b><br/>+ reserveBook(): Reservation<br/>+ cancelReservation(): void<br/>+ markReservationReady(): void<br/>+ processNextReservation(): Reservation"]
        
        RecommendationService["<b>RecommendationService</b><br/>+ getRecommendations(): List<BookRecommendation><br/>+ getGenreBasedRecs(): List<BookRecommendation><br/>+ getHistoryBasedRecs(): List<BookRecommendation>"]
        
        BranchService["<b>BranchService</b><br/>+ createBranch(): LibraryBranch<br/>+ getBranchById(): LibraryBranch<br/>+ getAllBranches(): List<LibraryBranch>"]
    end
    
    subgraph Repositories["Data Access Layer"]
        BookRepo["<b>BookRepository</b><br/>+ findByIsbn(): Book<br/>+ findByTitle(): List<Book><br/>+ searchBooks(): List<Book>"]
        
        PatronRepo["<b>PatronRepository</b><br/>+ findByEmail(): Patron<br/>+ findByMemberId(): Patron"]
        
        BorrowingRepo["<b>BorrowingRecordRepository</b><br/>+ findByPatronId(): List<BorrowingRecord><br/>+ findOverdueRecords(): List<BorrowingRecord>"]
        
        ReservationRepo["<b>ReservationRepository</b><br/>+ findByBookId(): List<Reservation><br/>+ findActiveByPatronId(): List<Reservation>"]
        
        BranchRepo["<b>LibraryBranchRepository</b><br/>+ findByBranchName(): LibraryBranch<br/>+ findByCity(): List<LibraryBranch>"]
    end
    
    subgraph Controllers["REST API Layer"]
        BookCtrl["<b>BookController</b><br/>GET /api/books<br/>POST /api/books<br/>GET /api/books/search"]
        
        PatronCtrl["<b>PatronController</b><br/>GET /api/patrons<br/>POST /api/patrons<br/>PUT /api/patrons/{id}"]
        
        LendingCtrl["<b>LendingController</b><br/>POST /api/lending/checkout<br/>POST /api/lending/{id}/return<br/>GET /api/lending/patron/{id}"]
        
        ReservationCtrl["<b>ReservationController</b><br/>POST /api/reservations<br/>DELETE /api/reservations/{id}<br/>GET /api/reservations/patron/{id}"]
    end
    
    subgraph Patterns["Design Pattern Components"]
        Observer["<b>Observer Pattern</b><br/>ReservationObserver<br/>NotificationObserver<br/>ReservationSubject"]
        
        Factory["<b>Factory Pattern</b><br/>BookFactory<br/>+ createBook()"]
        
        Strategy["<b>Strategy Pattern</b><br/>RecommendationStrategy<br/>GenreBasedStrategy<br/>PopularityBasedStrategy"]
    end
    
    subgraph Utils["Utilities"]
        RecommendationAlgo["<b>RecommendationAlgorithm</b><br/>+ calculateMatchScore()<br/>+ rankRecommendations()"]
        
        Exceptions["<b>Custom Exceptions</b><br/>BookNotFoundException<br/>PatronNotFoundException<br/>BookNotAvailableException"]
    end
    
    %% Relationships
    BookService -->|uses| BookRepo
    PatronService -->|uses| PatronRepo
    LendingService -->|uses| BorrowingRepo
    LendingService -->|uses| BookRepo
    LendingService -->|uses| PatronRepo
    
    ReservationService -->|uses| ReservationRepo
    ReservationService -->|uses| BookRepo
    ReservationService -->|uses| PatronRepo
    ReservationService -->|notifies via| Observer
    
    RecommendationService -->|uses| PatronRepo
    RecommendationService -->|uses| BookRepo
    RecommendationService -->|implements| Strategy
    RecommendationService -->|uses| RecommendationAlgo
    
    BranchService -->|uses| BranchRepo
    BookService -->|uses| Factory
    
    BookCtrl -->|delegates to| BookService
    PatronCtrl -->|delegates to| PatronService
    LendingCtrl -->|delegates to| LendingService
    ReservationCtrl -->|delegates to| ReservationService
    
    BorrowingRecord -->|references| Book
    BorrowingRecord -->|references| Patron
    Reservation -->|references| Book
    Reservation -->|references| Patron
    Book -->|belongs to| LibraryBranch
    
    Style Observer fill:#ffcccc
    Style Factory fill:#ccffcc
    Style Strategy fill:#ccccff
```

## 🚀 Getting Started

### Prerequisites

- Java 17 or higher
- Maven 3.6 or higher
- Git

### Installation

1. **Clone the repository**
   ```bash
   git clone <repository-url>
   cd library-management-system/librarymanagementsystem
   ```

2. **Build the project**
   ```bash
   mvn clean package
   ```

3. **Run the application**
   ```bash
   mvn spring-boot:run
   ```

   The application will start at `http://localhost:8080`

### H2 Database Console

For development/testing, the H2 database console is available at:
- **URL**: `http://localhost:8080/h2-console`
- **JDBC URL**: `jdbc:h2:mem:librarydb`
- **Username**: `sa`
- **Password**: (blank)

## 📋 API Endpoints

### Books API
```
GET     /api/books                          # Get all available books
POST    /api/books                          # Add a new book
GET     /api/books/{id}                     # Get book by ID
PUT     /api/books/{id}                     # Update book information
DELETE  /api/books/{id}                     # Remove book from inventory
GET     /api/books/search?keyword=...       # Search books (title, author, genre)
GET     /api/books/search/title?title=...   # Search by title
GET     /api/books/search/author?author=... # Search by author
GET     /api/books/search/isbn?isbn=...     # Search by ISBN
GET     /api/books/genre/{genre}            # Get books by genre
GET     /api/books/branch/{branchId}        # Get books in a branch
POST    /api/books/{bookId}/transfer        # Transfer book between branches
```

### Patrons API
```
GET     /api/patrons                        # Get all patrons
POST    /api/patrons                        # Register new patron
GET     /api/patrons/{id}                   # Get patron by ID
PUT     /api/patrons/{id}                   # Update patron information
GET     /api/patrons/email/{email}          # Get patron by email
GET     /api/patrons/memberId/{memberId}    # Get patron by member ID
GET     /api/patrons/search/firstName       # Search patrons by first name
GET     /api/patrons/search/lastName        # Search patrons by last name
PUT     /api/patrons/{id}/membership-status # Update membership status
POST    /api/patrons/{id}/preferences/genre # Add preferred genre
```

### Lending API
```
POST    /api/lending/checkout               # Checkout a book
POST    /api/lending/{recordId}/return      # Return a book
GET     /api/lending/patron/{patronId}/history    # Get borrowing history
GET     /api/lending/patron/{patronId}/active     # Get active loans
GET     /api/lending/book/{bookId}/history        # Get book borrowing history
GET     /api/lending/overdue                      # Get overdue records
POST    /api/lending/{recordId}/renew            # Renew a loan
```

### Reservations API
```
POST    /api/reservations                   # Create a book reservation
GET     /api/reservations/patron/{patronId} # Get patron's reservations
GET     /api/reservations/patron/{patronId}/active # Get active reservations
GET     /api/reservations/book/{bookId}     # Get reservations for a book
POST    /api/reservations/{id}/ready        # Mark reservation as ready
POST    /api/reservations/{id}/pickup       # Mark reservation as picked up
DELETE  /api/reservations/{id}              # Cancel a reservation
POST    /api/reservations/process/{bookId}  # Process next reservation in queue
```

## 🔍 Core Features in Detail

### 1. Book Management
- Add, update, and remove books from inventory
- Track available and total copies
- Comprehensive search functionality (by title, author, ISBN, genre)
- Genre-based categorization
- Branch-specific inventory

### 2. Patron Management
- Register new patrons with unique member IDs
- Update patron information
- Track borrowing history
- Manage membership status
- Store preferred genres for recommendations

### 3. Lending Process
- Checkout and return functionality with date tracking
- Due date calculation (14 days default)
- Loan renewal with extended due dates
- Overdue detection and tracking
- Borrowing history per patron and per book

### 4. Inventory Management
- Real-time tracking of available copies
- Automatic status updates based on availability
- Book location management across branches
- Multi-branch support with transfer capability

### 5. Reservation System
- Queue-based reservation system
- Automatic notification when books become available
- Reservation expiration handling (7 days)
- Patron notification system using Observer pattern
- Queue position management

### 6. Recommendation System
- Genre-based recommendations
- History-based recommendations using algorithm
- Ranking recommendations by match score
- Similar book finding
- Efficient algorithm implementation using appropriate data structures

### 7. Multi-branch Support
- Multiple library branches management
- Inter-branch book transfers
- Branch-specific operations
- Location-aware inventory

## 🏆 OOP & SOLID Principles Applied

### Encapsulation
- Private fields with public getters/setters
- Business logic encapsulated in service layer
- Entities manage their own business rules

### Polymorphism
- Strategy pattern for multiple recommendation algorithms
- Observer pattern for multiple notification types
- Inheritance for custom exceptions

### Abstraction
- Service interfaces defining contracts
- Repository interfaces for data access
- Observer interface for notification system

### Single Responsibility Principle
- Each service handles one domain
- Each repository handles one entity
- Each controller handles one API resource

### Open/Closed Principle
- New recommendation strategies can be added without modifying existing code
- New observers can be added to the notification system

### Liskov Substitution Principle
- All strategy implementations are interchangeable
- All observer implementations follow the contract

### Interface Segregation Principle
- Focused, minimal interfaces
- Clients depend only on methods they use

### Dependency Inversion Principle
- Services depend on abstractions (repositories), not concrete classes
- Spring manages dependency injection

## 📊 Data Structures Used

- **List**: For storing collections of books, patrons, lending records
- **Set**: For patron preferred genres (efficient uniqueness)
- **Map**: For genre frequency analysis in recommendation algorithm
- **PriorityQueue**: For efficient recommendation ranking

## 🧪 Testing

Run the test suite with:
```bash
mvn test
```

The basic integration test ensures the Spring context loads correctly.

## 📝 Logging

The application uses SLF4J with Logback for comprehensive logging:
- Logs are written to `logs/library-management.log`
- Console output is formatted for readability
- Package-specific logging levels can be configured

## 🤝 Contributing

This is a demonstration project showcasing software engineering best practices. For improvements:

1. Follow SOLID principles
2. Maintain existing architectural patterns
3. Add comprehensive logging
4. Write unit tests for new features
5. Update documentation

## 📄 License

This project is provided as an educational resource.

## 🎓 Learning Outcomes

By studying this project, you'll understand:

1. **Spring Boot Architecture**: Layered architecture with services, repositories, and controllers
2. **OOP Principles**: Real-world application of OOP concepts
3. **Design Patterns**: Implementation of Observer, Factory, and Strategy patterns
4. **SOLID Design**: Practical application of SOLID principles
5. **RESTful API Design**: Building clean, intuitive REST endpoints
6. **Database Design**: Entity relationships and JPA mappings
7. **Spring Data JPA**: Custom queries and repository patterns
8. **Logging Best Practices**: Structured logging for debugging and monitoring
9. **Exception Handling**: Custom exceptions and error management
10. **Application Configuration**: Spring configuration and bean management

## 📞 Support

For questions or issues related to this project, please refer to the code comments and documentation throughout the codebase.

---

**Built with ❤️ using Java, Spring Boot, and best practices in software engineering**
