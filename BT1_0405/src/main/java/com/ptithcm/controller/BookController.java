package com.ptithcm.controller;

import com.ptithcm.model.Book;
import com.ptithcm.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@Controller
public class BookController {
    @Autowired
    private BookService bookService;
    @GetMapping("/books/list")
    public String showBooks(Model model){
        model.addAttribute("books",bookService.getBooks());
        return "books-list";

    }
@GetMapping("/books/create")
    public String createBook(Model model){
        model.addAttribute("book",new Book());
        return "book-form";
}
    @PostMapping("/books/create")
    public String createBook(@ModelAttribute("book") Book book) {
        bookService.createBooks(book);
        return "redirect:/books/list";
    }
    @GetMapping("/books/delete/{id}")
    public String deleteBook(@PathVariable("id") Long id){
        bookService.deleteBook(id);
        return "redirect:/books/list";
    }
    @GetMapping("/books/edit/{id}")
    public String editBook(@PathVariable("id") Long id, Model model) {
        Book book = bookService.getBookById(id);
        model.addAttribute("book", book);
        return "book-edit";
    }

    @PostMapping("/books/update")
    public String updateBook(@ModelAttribute("book") Book book) {
        bookService.updateBook(book);
        return "redirect:/books/list";
    }

}
