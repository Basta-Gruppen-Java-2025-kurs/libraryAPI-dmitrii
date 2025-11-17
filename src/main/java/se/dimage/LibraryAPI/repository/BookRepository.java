package se.dimage.LibraryAPI.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import se.dimage.LibraryAPI.model.Book;

public interface BookRepository extends JpaRepository<Book, Long> {
}
