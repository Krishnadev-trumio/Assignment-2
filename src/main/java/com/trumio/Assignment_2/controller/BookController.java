package com.trumio.Assignment_2.controller;


import com.trumio.Assignment_2.Utils.CustomUserDetails;
import com.trumio.Assignment_2.model.Book;
import com.trumio.Assignment_2.model.User;
import com.trumio.Assignment_2.repository.UserRepo;
import com.trumio.Assignment_2.service.BookService;
import com.trumio.Assignment_2.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
public class BookController {

    private final BookService bookService;
    private final UserService userService;

    public BookController(BookService bookService,UserRepo userRepo , UserService userServic) {
        this.bookService = bookService;
        this.userService=userServic;
    }



    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    @GetMapping("/user/fetchAll")
    public List<Book> getALL(){
        return bookService.getAllBook();
    }

    @PreAuthorize("hasAnyRole('ADMIN')")
    @PostMapping("/admin/addBook")
    public ResponseEntity<Map<String,String>> addBook(@RequestBody Book book , Authentication authentication){
        Map<String ,String> h = new HashMap<>();
        User user = userService.getAdmin(authentication);
        book.setUser(user);
        bookService.createBook(book);
        h.put("Book assigned to",user.getUsername());
        return ResponseEntity.status(200).body(h);
    }
}
