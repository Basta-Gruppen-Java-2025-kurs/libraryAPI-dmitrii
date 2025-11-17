package se.dimage.LibraryAPI.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import se.dimage.LibraryAPI.dto.BookResponseDTO;
import se.dimage.LibraryAPI.service.BookService;

import java.util.List;

@RestController
@RequestMapping("/books")
@RequiredArgsConstructor
@Validated
public class BookController {

    private final BookService service;

    @GetMapping
    public ResponseEntity<List<BookResponseDTO>> listAllBooks() {
        return null;
    }
}
