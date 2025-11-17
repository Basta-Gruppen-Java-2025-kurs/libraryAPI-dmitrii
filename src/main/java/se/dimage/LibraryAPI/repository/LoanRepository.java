package se.dimage.LibraryAPI.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import se.dimage.LibraryAPI.model.Loan;

public interface LoanRepository extends JpaRepository<Loan, Long> {
}
