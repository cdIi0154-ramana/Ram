package com.example.book_management.Entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import lombok.*;

import java.util.List;

@Entity
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ToString(exclude = "authors")

public class Author {
    @Id
    @GeneratedValue
    private Long id;
    private String authorname ;
    @ManyToMany(mappedBy = "authors")

    private List<Book> books;


}
