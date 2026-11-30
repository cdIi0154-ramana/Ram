package com.example.book_management.Controller;

import com.example.book_management.Entity.Author;
import com.example.book_management.Service.AuthorService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/author")
public class AuthorController {
    private final AuthorService authorService;
    @PostMapping("/create")
    ResponseEntity<Author> createauthor(@RequestBody Author author){
        return new ResponseEntity<>(authorService.createauthor(author), HttpStatus.CREATED);
    }
    @GetMapping("/{id}")
    ResponseEntity<Author> getauthorbyid(@PathVariable Long id){
        return new ResponseEntity<>( authorService.findauthorbyid(id),HttpStatus.OK);
    }
    @GetMapping("/allauthor")
    ResponseEntity<List<Author>> getallauthor(){
        return new ResponseEntity<>( authorService.findall(), HttpStatus.OK);

    }
    @DeleteMapping("/delete")
    ResponseEntity<Void> deleteauthor(@RequestParam Long id){
        if (!authorService.deleteauthor(id)) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }


}
