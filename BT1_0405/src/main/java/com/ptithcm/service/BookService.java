package com.ptithcm.service;

import com.ptithcm.model.Book;
import com.ptithcm.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {
@Autowired
    private BookRepository bookRepository;

public List<Book> getBooks(){
    return bookRepository.getAllBooks();
}
public void createBooks(Book book){
    bookRepository.createBooks(book);
}
public void deleteBook(Long id){
    bookRepository.deleteBooks(id);
}
    public Book getBookById(Long id) {
        return bookRepository.getBookById(id);
    }

    public void updateBook(Book book) {
        bookRepository.updateBook(book);
    }

}
