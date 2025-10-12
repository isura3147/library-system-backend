package edu.icet.service;

import edu.icet.model.dto.Book;
import edu.icet.model.entities.BookEntity;
import edu.icet.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class BookService {

    @Autowired
    BookRepository bookRepository;

    public void addBook(Book book) {
        bookRepository.save(new BookEntity(
                book.getId(),
                book.getTitle(),
                book.getAuthor(),
                book.getPublisher(),
                book.getIsbn(),
                book.getCategory(),
                book.getAvailableCopies()
        ));
    }


    public Book displayById(String bookId) {
        Optional<BookEntity> byId = bookRepository.findById(Long.parseLong(bookId));
        BookEntity bookEntity = byId.orElseThrow();

        return new Book(
          bookEntity.getId(),
          bookEntity.getTitle(),
          bookEntity.getAuthor(),
          bookEntity.getPublisher(),
          bookEntity.getIsbn(),
          bookEntity.getCategory(),
          bookEntity.getAvailableCopies()
        );
    }

    public List<Book> getAllBooks() {
        List<Book> books = new ArrayList<>();
        for (BookEntity bookEntity : bookRepository.findAll()) {
            books.add(new Book(
                    bookEntity.getId(),
                    bookEntity.getTitle(),
                    bookEntity.getAuthor(),
                    bookEntity.getPublisher(),
                    bookEntity.getIsbn(),
                    bookEntity.getCategory(),
                    bookEntity.getAvailableCopies()
            )) ;
        }
        return books;
    }

    public void updateBook(String bookId, Book book) {
        bookRepository.save(new BookEntity(
                Long.parseLong(bookId),
                book.getTitle(),
                book.getAuthor(),
                book.getPublisher(),
                book.getIsbn(),
                book.getCategory(),
                book.getAvailableCopies()
        ));
    }

    public void deleteBook(String bookId) {
        bookRepository.deleteById(Long.parseLong(bookId));
    }
}
