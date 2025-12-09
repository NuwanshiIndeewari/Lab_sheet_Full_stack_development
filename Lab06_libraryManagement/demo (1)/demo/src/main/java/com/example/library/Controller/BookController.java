package com.example.library.Controller;

import com.example.library.Model.Book;
import com.example.library.Service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/books")
public class BookController {
    @Autowired
    private BookService bookService;

    @PostMapping
    public Book addBook(@RequestBody Book book) {
        return bookService.addBook(book);
    }

    @GetMapping
    public List<Book> getAllBooks() {
        return bookService.getAllBooks();
    }

    @GetMapping("/{id}")
    public Optional<Book> getBookById(@PathVariable String id) {
        return bookService.getBookById(id);
    }

    @PutMapping("/{id}")
    public Book updateBook(@PathVariable String id, @RequestBody Book book) {
        return bookService.updateBook(id, book);
    }

    @DeleteMapping("/{id}")
    public void deleteBook(@PathVariable String id) {
        bookService.deleteBookById(id);
    }

    @GetMapping("/year/{year}")
    public List<Book> findByPublicationYear(@PathVariable int year) {
        return bookService.findBooksByPublicationYear(year);
    }

    @GetMapping("/{id}/genre")
    public String getGenreByBookId(@PathVariable String id) {
        return bookService.getGenreByBookId(id);
    }

    @DeleteMapping("/year/{year}")
    public void deleteBooksByPublicationYear(@PathVariable int year) {
        bookService.deleteBooksByPublicationYear(year);
    }



}
