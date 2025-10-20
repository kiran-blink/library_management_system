package com.LibraryManagementSystem.LMS.Repository;

import com.LibraryManagementSystem.LMS.Entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepository extends JpaRepository<Book, Long> {

}
