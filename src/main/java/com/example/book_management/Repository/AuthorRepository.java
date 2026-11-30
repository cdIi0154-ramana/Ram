package com.example.book_management.Repository;
import com.example.book_management.Entity.Author;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;

import java.util.List;


@Component
public interface AuthorRepository extends JpaRepository<Author, Long> {

    List<Author> id(Long id);
    @Query("SELECT a from Author a where a.authorname=:name")
    List<Author> findByName(String name);
}


