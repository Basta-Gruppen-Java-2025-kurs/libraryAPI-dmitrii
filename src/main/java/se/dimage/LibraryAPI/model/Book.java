package se.dimage.LibraryAPI.model;

import jakarta.persistence.*;

@Entity
@Table(name = "books")
public class Book {
    @Column(nullable = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false)
    private String author;
}
