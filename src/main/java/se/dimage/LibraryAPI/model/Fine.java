package se.dimage.LibraryAPI.model;

import jakarta.persistence.*;

import java.sql.Date;

@Entity
@Table(name = "fines")
public class Fine {
    @Column(nullable = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    @ManyToOne
    @JoinColumn(name = "loan_id", nullable = false)
    Loan loan;

    @Column(nullable = false)
    Date issueDate;

    @Column
    Date paidDate;
}
