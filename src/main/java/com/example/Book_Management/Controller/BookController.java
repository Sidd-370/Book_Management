package com.example.Book_Management.Controller;

import com.example.Book_Management.entity.Book;
import com.example.Book_Management.repository.BookRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/books")
public class BookController {

    private final BookRepository repo;

    public BookController(BookRepository repo) {
        this.repo = repo;
    }

    // POST /books
    @PostMapping
    public Book addBook(@RequestBody Book book) {
        return repo.save(book);
    }

    // GET /books
    @GetMapping
    public List<Book> getAllBooks() {
        return repo.findAll();
    }

    // PUT /books/{id}
    @PutMapping("/{id}")
    public Book updateBook(@PathVariable Long id,
                           @RequestBody Book updatedBook) {
        return repo.findById(id).map(book -> {
            book.setTitle(updatedBook.getTitle());
            book.setAuthor(updatedBook.getAuthor());
            return repo.save(book);
        }).orElseThrow(() -> new RuntimeException("Book not found"));
    }

    // DELETE /books/{id}
    @DeleteMapping("/{id}")
    public String deleteBook(@PathVariable Long id) {
        repo.deleteById(id);
        return "Book deleted successfully";
    }
}
