package com.example.book_management.Repository;

import com.example.book_management.Entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.config.JpaRepositoryConfigExtension;
import org.springframework.stereotype.Component;

import java.util.List;


@Component
public interface BookRepository extends JpaRepository<Book,Long> {

    @Query("SELECT b from Book b where b.title=:title")
    List<Book> findByTitle(String title);
    @Query("SELECT b from Book b where b.Author=:author")
    List<Book> findByAuthor(String author);
    @Query("SELECT b from Book b where b.category=:category")
    List<Book> findByCategory(String category);
    @Query("SELECT b from Book b where b.price=:price")
    List<Book> findByPrice(Double price);
    @Query ("Select b from Book b  where b.id=:id")
    List<Book> findAllById(Long id);

    boolean existsByTitle(String title);
}
