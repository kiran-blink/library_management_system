package com.LibraryManagementSystem.LMS.Service;

import com.LibraryManagementSystem.LMS.Entity.Book;
import com.LibraryManagementSystem.LMS.Repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {
    private final BookRepository bookRepo;

    public BookService(BookRepository bookRepo) {
        this.bookRepo = bookRepo;
    }

    // CRUD operations
    public Book addBook(Book book) {
        return bookRepo.save(book);
    }

    public Book updateBook(Book book) {
        return bookRepo.save(book);
    }

    public void deleteBook(Long id) {
        bookRepo.deleteById(id);
    }

    public List<Book> getAllBooks() {
        return bookRepo.findAll();
    }

    // Lend book
    public String lendBook(Long id) {
        Book book = bookRepo.findById(id).orElse(null);
        if (book == null) return "Book not found!";
        if (book.getCopies() <= 0) return "No copies available!";
        book.setCopies(book.getCopies() - 1);
        bookRepo.save(book);
        return "Book lent successfully. Remaining copies: " + book.getCopies();
    }

    // Return book
    public String returnBook(Long id) {
        Book book = bookRepo.findById(id).orElse(null);
        if (book == null) return "Book not found!";
        book.setCopies(book.getCopies() + 1);
        bookRepo.save(book);
        return "Book returned successfully. Available copies: " + book.getCopies();
    }
}
