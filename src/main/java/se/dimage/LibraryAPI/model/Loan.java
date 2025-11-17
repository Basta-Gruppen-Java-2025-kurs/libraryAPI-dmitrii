package se.dimage.LibraryAPI.model;

import jakarta.persistence.*;

import java.sql.Date;

@Entity
@Table(name = "loans")
public class Loan {
    @Column(nullable = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    @JoinColumn(name = "user_id", nullable = false)
    User user;

    @ManyToOne
    @JoinColumn(name = "book_id", nullable = false)
    Book book;

    @Column(nullable = false)
    Date takenDate;

    @Column
    Date lastProlongDate;

    @Column
    Date returnDate;
}
