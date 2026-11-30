package com.example.book_management.Entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString(exclude = "books")

public class Book {
    @Id
    @GeneratedValue
    private Long id;
   private String title;
   private String Author;
   private Double price;
   private String category;
   @ManyToMany
    @JoinTable(name="book_author",
    joinColumns = @JoinColumn(name = "book_id"),
    inverseJoinColumns = @JoinColumn(name = "author_id"))
   @JsonIgnore
   private List<Author> authors;



}
