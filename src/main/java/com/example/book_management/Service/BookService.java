package com.example.book_management.Service;

import com.example.book_management.Entity.Book;
import com.example.book_management.Repository.BookRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor

public class BookService {
    private final BookRepository bookRepository;
    public Book create(Book book){
        return bookRepository.save(book);
    }
    public Book findbookbyid(Long id){
        return bookRepository.findById(id).orElseThrow(() -> new RuntimeException("Book not found"));
    }
    public List<Book> findallbook(){
        return bookRepository.findAll();
    }
    public void deletebook(Long id){
         bookRepository.deleteById(id);
    }
    public Book updatebook(Book book,Long id){
          if(!bookRepository.existsById(id)){
              throw new RuntimeException("The book in "+id+"not found");
          }
          book.setId(id);
        return   bookRepository.save(book);
    }
    public Page<Book> page(int page,int size){
        return bookRepository.findAll(PageRequest.of(page,size));
    }
    public List <Book> findbooksbytitle(String title){
        return bookRepository.findByTitle(title);
    }
    public List <Book> findbooksbyauthor(String author){
        return bookRepository.findByAuthor(author);
    }
    public List <Book> findbooksbycategory(String category){
        return bookRepository.findByCategory(category);
    }
    public List <Book> findbooksbyprice(Double price){
        return bookRepository.findByPrice(price);
    }

}
