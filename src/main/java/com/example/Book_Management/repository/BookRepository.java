package com.example.Book_Management.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.Book_Management.entity.Book;

public interface BookRepository extends JpaRepository<Book, Long> {
}
