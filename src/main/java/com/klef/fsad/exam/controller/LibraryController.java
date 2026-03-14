package com.klef.fsad.exam.controller;


import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.klef.fsad.exam.model.Book;

@RestController
public class LibraryController {

    List<Book> books = new ArrayList<>();

    // 1. Welcome message
    @GetMapping("/welcome")
    public String welcome() {
        return "Welcome to the Online Library!";
    }

    // 2. Count books
    @GetMapping("/count")
    public int count() {
        return books.size();
    }

    // 3. Sample price
    @GetMapping("/price")
    public double price() {
        return 499.99;
    }

    // 4. List of books
    @GetMapping("/books")
    public List<String> getBooks() {
        List<String> titles = new ArrayList<>();
        titles.add("Java Programming");
        titles.add("Spring Boot Guide");
        titles.add("Data Structures");
        return titles;
    }

    // 5. Book by ID (PathVariable)
    @GetMapping("/books/{id}")
    public String getBook(@PathVariable int id) {
        return "Book details for ID: " + id;
    }

    // 6. Search book (RequestParam)
    @GetMapping("/search")
    public String search(@RequestParam String title) {
        return "You searched for book: " + title;
    }

    // 7. Author name
    @GetMapping("/author/{name}")
    public String author(@PathVariable String name) {
        return "Books written by author: " + name;
    }

    // 8. Add book
    @PostMapping("/addbook")
    public String addBook(@RequestBody Book book) {
        books.add(book);
        return "Book added successfully!";
    }

    // 9. View books
    @GetMapping("/viewbooks")
    public List<Book> viewBooks() {
        return books;
    }
}