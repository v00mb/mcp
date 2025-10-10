package com.example.mcp_server.graphql;

import com.coxautodev.graphql.tools.GraphQLQueryResolver;
import com.example.mcp_server.model.Author;
import com.example.mcp_server.model.Book;
import com.example.mcp_server.repository.AuthorRepository;
import com.example.mcp_server.repository.BookRepository;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class CatalogQueryResolver implements GraphQLQueryResolver {

    private final AuthorRepository authorRepository;
    private final BookRepository bookRepository;

    public CatalogQueryResolver(AuthorRepository authorRepository, BookRepository bookRepository) {
        this.authorRepository = authorRepository;
        this.bookRepository = bookRepository;
    }

    public List<Author> authors() {
        return authorRepository.findAll();
    }

    public Author author(Long id) {
        return authorRepository.findById(id).orElse(null);
    }

    public List<Author> searchAuthors(String name) {
        return authorRepository.findByNameContainingIgnoreCase(name);
    }

    public List<Book> books() {
        return bookRepository.findAll();
    }

    public Book book(Long id) {
        return bookRepository.findById(id).orElse(null);
    }

    public List<Book> searchBooks(String title) {
        return bookRepository.findByTitleContainingIgnoreCase(title);
    }

    public List<Book> booksByAuthor(Long authorId) {
        return bookRepository.findByAuthorsId(authorId);
    }

}