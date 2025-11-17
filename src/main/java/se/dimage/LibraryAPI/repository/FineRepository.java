package se.dimage.LibraryAPI.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import se.dimage.LibraryAPI.model.Fine;

public interface FineRepository extends JpaRepository<Fine, Long> {
}
