package se.dimage.LibraryAPI.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import se.dimage.LibraryAPI.model.User;

public interface UserRepository extends JpaRepository<User, Long> {
}
