package com.example.book_management.Service;

import com.example.book_management.Entity.Author;
import com.example.book_management.Repository.AuthorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AuthorService {
    private final AuthorRepository authorRepository;
    public Author createauthor(Author author){
        return authorRepository.save(author);
    }
    public Author findauthorbyid(Long id){
        return authorRepository.findById(id) .orElseThrow(()->new RuntimeException("The author with id "+id+"not found"));
    }
    public List<Author> findall(){
        return authorRepository.findAll();
    }
    public Author updateauthor(Author author ,Long id){
        if(!authorRepository.existsById(id)){
            throw new RuntimeException("the author with id"+id+"does not exist");
        }
        author.setId(id);
       return authorRepository.save(author);
    }
    public boolean deleteauthor(Long id){
        if (!authorRepository.existsById(id)) {
            return false;
        }
        authorRepository.deleteById(id);
        return true;
    }

}
