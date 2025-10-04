package com.example.demo.service;

import com.example.demo.entity.Book;
import com.example.demo.repository.BookRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BookService {
    private final BookRepository bookRepository;
    public Book addBook(Book book){
        return bookRepository.save(book);
    }

    public List<Book> getAllBooks(){
        return bookRepository.findAll();
    }
    public List<Book> searchBooks(String query){
        return bookRepository.findByTitleContaining(query);
    }

    public String borrowBook(String id){
        Book book= bookRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("Book not found"));
        if(!book.isAvailable()) throw new RuntimeException("Already borrowed");
        book.setAvailable(false);
        bookRepository.save(book);
        return "book borrowed successfully";
    }
    public String returnBook(String id) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Book Not found"));
        book.setAvailable(true);
        bookRepository.save(book);
        return "Book returned Successfully";
    }
}
