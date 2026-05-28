package re.edu.hackathon.service;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;
import re.edu.hackathon.dto.request.BookRequestDto;
import re.edu.hackathon.entity.Book;
import re.edu.hackathon.repository.BookRepository;
import re.edu.hackathon.utils.emuns.Status;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class BookServiceImpl implements IBookService {

    private final BookRepository bookRepository;

    @Override
    public ResponseEntity<?> getAll() {
        return ResponseEntity.ok(bookRepository.findAll());
    }

    @Override
    public ResponseEntity<?> getById(Long id) {
        return ResponseEntity.ok(bookRepository.findById(id));
    }

    @Override
    public ResponseEntity<?> createBook(BookRequestDto bookRequestDto) {
        Book book = Book
                .builder()
                .title(bookRequestDto.getTitle())
                .author(bookRequestDto.getAuthor())
                .price(bookRequestDto.getPrice())
                .status(Status.AVAILABLE)
                .is_deleted(bookRequestDto.is_deleted())
                .build();

        Book saveBook = bookRepository.save(book);

        return ResponseEntity.status(HttpStatus.CREATED).body(saveBook);
    }

    @Override
    public ResponseEntity<?> updateBook(Long id, BookRequestDto bookRequestDto) {
       Optional<Book> book = bookRepository.findById(id);

        if(book.isPresent()){

            Book updateBook = book.get();
            updateBook.setTitle(bookRequestDto.getTitle());
            updateBook.setAuthor(bookRequestDto.getAuthor());
            updateBook.setPrice(bookRequestDto.getPrice());
            updateBook.setStatus(bookRequestDto.getStatus());
            updateBook.set_deleted(bookRequestDto.is_deleted());


            Book saveBook = bookRepository.save(updateBook);

            return ResponseEntity.ok(saveBook);
        }else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Không tìm thấy sản phẩm với id: " + id);
        }

    }

    @Override
    public ResponseEntity<?> deleteBook(Long id) {

        Optional<Book> book = bookRepository.findById(id);

        if (book.isPresent()) {
            bookRepository.delete(book.get());
            return ResponseEntity.ok("Xóa sản phẩm thành công");
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Không tìm thấy sản phẩm với id: " + id);
        }

    }

    @Override
    public ResponseEntity<?> searchBook(String keyWord) {

        if (keyWord == null || keyWord.trim().isEmpty()) {
            List<Book> all = bookRepository.findAll();
            return ResponseEntity.ok(all);
        }
        List<Book> results = bookRepository
                .findByTitleContainingIgnoreCaseOrderByAuthor(keyWord);
        return ResponseEntity.ok(results);

    }

}
