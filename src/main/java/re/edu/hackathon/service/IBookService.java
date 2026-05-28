package re.edu.hackathon.service;

import org.springframework.http.ResponseEntity;
import re.edu.hackathon.dto.request.BookRequestDto;

public interface IBookService {
    public ResponseEntity<?> getAll();

    public ResponseEntity<?> getById(Long id);

    public ResponseEntity<?> createBook(BookRequestDto bookRequestDto);

    public ResponseEntity<?> updateBook(Long id, BookRequestDto bookRequestDto);

    public ResponseEntity<?> deleteBook(Long id);

    public ResponseEntity<?> searchBook(String keyWord);
}
