package re.edu.hackathon.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import re.edu.hackathon.dto.request.BookRequestDto;
import re.edu.hackathon.service.IBookService;

@RestController
@RequestMapping("/api/v1/books")
@RequiredArgsConstructor
public class BookController {

    private final IBookService bookService;

    @RequestMapping
    public ResponseEntity<?> getAll(){
        return bookService.getAll();
    }

    @RequestMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable long id){
        return bookService.getById(id);
    }

    @RequestMapping("/search")
    public ResponseEntity<?> searchBook(@PathVariable String keyWord){
        return bookService.searchBook(keyWord);
    }

    @PostMapping
    public ResponseEntity<?> createBook(@Valid @RequestBody BookRequestDto bookRequestDto){
        return bookService.createBook(bookRequestDto);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateBook(@PathVariable Long id, @Valid @RequestBody BookRequestDto bookRequestDto){
        return bookService.updateBook(id, bookRequestDto);
    }

    @DeleteMapping("/id")
    public ResponseEntity<?> deleteBook(@PathVariable Long id){
        return bookService.deleteBook(id);
    }

}
