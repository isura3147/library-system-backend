package edu.icet.controller;

import edu.icet.model.dto.Book;
import edu.icet.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class BookController {

    @Autowired
    BookService bookService;

    @PostMapping("/addBook")
    public void callAddBook(@RequestBody Book book) {
        bookService.addBook(book);
    }

    @GetMapping("/id/{bookId}")
    public Book displayById(@PathVariable String bookId) {
        return bookService.displayById(bookId);
    }

    @GetMapping("/getAllBooks")
    public List<Book> getAllBooks() {
        return bookService.getAllBooks();
    }

    @PutMapping("/updateBook/{bookId}")
    public void updateBook(@PathVariable String bookId, @RequestBody Book book) {
        bookService.updateBook(bookId, book);
    }

    @DeleteMapping("/deleteBook/{bookId}")
    public void deleteBook(@PathVariable String bookId) {
        bookService.deleteBook(bookId);
    }
}