package com.trumio.Assignment_2.service;


import com.trumio.Assignment_2.model.Book;
import com.trumio.Assignment_2.repository.BookRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {
    private BookRepo bookRepo;

    public BookService(BookRepo bookRepo) {
        this.bookRepo = bookRepo;
    }

    public Book createBook(Book book){
        return bookRepo.save(book);
    }

    public List<Book> getAllBook(){
        return bookRepo.findAll();
    }
}
