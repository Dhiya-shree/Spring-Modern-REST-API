package com.mvc.books.controller;

import com.mvc.books.entity.Book;
import jakarta.annotation.PostConstruct;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api")
public class BookController {
    private final List<Book> books=new ArrayList<>();
    public BookController(){
    }
    @PostConstruct
    private void initialize(){
        books.addAll(List.of(
                new Book("A","Author A","science"),
                new Book("B","Author B","science"),
                new Book("C","Author C","math"),
                new Book("D","Author D","math")
        ));
    }

    @GetMapping
    public List<Book> getBooks(@RequestParam(required = false) String category){
        if(category==null){
            return  books;
        }

        return books.stream().filter(book->book.getCategory().equalsIgnoreCase(category))
                .toList();
    }

    @GetMapping("/{title}")
    public Book getBookByTitle(@PathVariable String title){
        return books.stream().filter(book->book.getTitle().equalsIgnoreCase(title))
                .findFirst()
                .orElse(null);
    }

    @PostMapping
    public void createBook(@RequestBody Book newBook){
        boolean isNewBook=books.stream().noneMatch(book->book.getTitle().equalsIgnoreCase(newBook.getTitle()));
        if(isNewBook){
            books.add(newBook);
        }
    }

    @PutMapping("/{title}")
    public void updateBook(@PathVariable String title,@RequestBody Book updated){
        Book oldBook=books.stream().filter(book->book.getTitle().equalsIgnoreCase(title)).findFirst().orElse(null);
      if(!updated.getCategory().isBlank()){
          oldBook.setCategory(updated.getCategory());
      }
        if(!updated.getAuthor().isBlank()){
            oldBook.setAuthor(updated.getAuthor());
        }

    }

    @DeleteMapping("/{title}")
    public  void deleteBook(@PathVariable String title){
        books.removeIf(book->book.getTitle().equalsIgnoreCase(title));
    }
}
