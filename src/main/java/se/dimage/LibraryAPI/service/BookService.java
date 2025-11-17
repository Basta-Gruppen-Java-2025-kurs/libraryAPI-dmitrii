package se.dimage.LibraryAPI.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import se.dimage.LibraryAPI.repository.BookRepository;

@Service
@RequiredArgsConstructor
public class BookService {
    private final BookRepository repository;
}
