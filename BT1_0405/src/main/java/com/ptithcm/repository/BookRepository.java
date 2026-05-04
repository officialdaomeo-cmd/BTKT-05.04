package com.ptithcm.repository;

import com.ptithcm.model.Book;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
@Repository
public class BookRepository {
    private static List<Book> bookList = new ArrayList<>();
    private static Long countBookId = 3L;

    static {
        bookList.add(new Book("Ssach doi song","SJenifer",1L,"Khoa Hoc", 1900,4,"Bai tho tru tinh"));
        bookList.add(new Book("Ssach tam ly","Jenifer",2L,"Tieu thuyet", 1900,4,"Bai tho tru tinh"));
    }
    public List<Book> getAllBooks(){
        return bookList;
    }
    public void createBooks(Book book){
        book.setId(countBookId++);
        bookList.add(book);

    }
    public void deleteBooks( Long id){
        bookList.removeIf(b->b.getId().equals(id));
    }
    public Book getBookById(Long id) {
        return bookList.stream().filter(b -> b.getId().equals(id)).findFirst().orElse(null);  // Tìm sách theo id
    }

    public void updateBook(Book updatedBook) {
        for (Book book : bookList) {
            if (book.getId().equals(updatedBook.getId())) {
                book.setTitle(updatedBook.getTitle());
                book.setAuthor(updatedBook.getAuthor());
                book.setGenre(updatedBook.getGenre());
                book.setYear(updatedBook.getYear());
                book.setPages(updatedBook.getPages());
                book.setPublisher(updatedBook.getPublisher());
            }
        }
    }
}
