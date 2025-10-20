package com.LibraryManagementSystem.LMS.Controller;


import com.LibraryManagementSystem.LMS.Entity.Book;
import com.LibraryManagementSystem.LMS.Service.BookService;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/books")
public class BookController {
    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    // CRUD
    @PostMapping("/add")
    public Book addBook(@RequestBody Book book) {
        return bookService.addBook(book);
    }

    @PutMapping("/update")
    public Book updateBook(@RequestBody Book book) {
        return bookService.updateBook(book);
    }

    @DeleteMapping("/delete/{id}")
    public String deleteBook(@PathVariable Long id) {
        bookService.deleteBook(id);
        return "Book deleted successfully";
    }

    @GetMapping("/view")
    public List<Book> getAllBooks() {
        return bookService.getAllBooks();
    }

    // Lend / Return
    @PostMapping("/lend/{id}")
    public String lendBook(@PathVariable Long id) {
        return bookService.lendBook(id);
    }

    @PostMapping("/return/{id}")
    public String returnBook(@PathVariable Long id) {
        return bookService.returnBook(id);
    }
}
