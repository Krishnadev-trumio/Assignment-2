package com.trumio.Assignment_2.repository;

import com.trumio.Assignment_2.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepo extends JpaRepository<Book,Long> {
}
