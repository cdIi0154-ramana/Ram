package com.example.book_management.Controller;

import com.example.book_management.Entity.Book;
import com.example.book_management.Service.BookService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/book")
public class BookController {
    private final BookService bookService;

    @PostMapping("/create")
    ResponseEntity<Book> create(@RequestBody Book book) {
        return new ResponseEntity<>(bookService.create(book), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    ResponseEntity<Book> getid(@PathVariable Long id) {
        return new ResponseEntity<>(bookService.findbookbyid(id), HttpStatus.OK);
    }

    @GetMapping("/allbook")
    ResponseEntity<List<Book>> getall() {
        return new ResponseEntity<>(bookService.findallbook(), HttpStatus.OK);
    }

    @PatchMapping("/{id}")
    ResponseEntity<Book> update(@PathVariable Long id, @RequestBody Book book) {
        return new ResponseEntity<>(bookService.updatebook(book, id), HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    ResponseEntity<Void> delete(@PathVariable Long id) {
        bookService.deletebook(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }

    @GetMapping("/pages")
    ResponseEntity<Page<Book>> pages(@RequestParam int page, @RequestParam int size) {
        return new ResponseEntity<>(bookService.page(page, size), HttpStatus.OK);
    }


    @GetMapping("/dummy")
    ResponseEntity<?> dummy() {
        String str = "Hello World";
        Integer a = 10;
        Integer b = 20;
        Integer c = a + b;
        return new ResponseEntity<>(c, HttpStatus.OK);

    }
    @GetMapping("/findbytitle")
    ResponseEntity<List <Book>> findbytitle(@RequestParam String title){
        return new ResponseEntity<>(bookService.findbooksbytitle(title),HttpStatus.OK);
    }
    @GetMapping("/findbyauthor")
    ResponseEntity<List <Book>> findbyauthor(@RequestParam String author) {
        return new ResponseEntity<>(bookService.findbooksbyauthor(author), HttpStatus.OK);
    }
    @GetMapping("/findbycategory")
    ResponseEntity<List <Book>> findbycategory(@RequestParam String category) {
        return new ResponseEntity<>(bookService.findbooksbycategory(category), HttpStatus.OK);
    }
    @GetMapping("/findbyprice")
    ResponseEntity<List <Book>> findbyprice(@RequestParam Double price) {
        return new ResponseEntity<>(bookService.findbooksbyprice(price), HttpStatus.OK);
    }
    @GetMapping("/hello")
    ResponseEntity<?> hello() {
        String str = "Hello world ";
        String str = "Hello ";
        Integer a = 10;
        Integer b = 40;
        Integer c = a + b;
        str += c.toString();
        return new ResponseEntity<>(str, HttpStatus.OK);

    }

}
